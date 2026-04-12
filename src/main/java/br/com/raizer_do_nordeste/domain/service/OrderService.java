package br.com.raizer_do_nordeste.domain.service;

import br.com.raizer_do_nordeste.application.dto.order.CreateOrderRequest;
import br.com.raizer_do_nordeste.application.dto.order.OrderItemRequest;
import br.com.raizer_do_nordeste.application.dto.order.OrderResponse;
import br.com.raizer_do_nordeste.application.usecase.OrderUseCase;
import br.com.raizer_do_nordeste.domain.enums.RequestChannel;
import br.com.raizer_do_nordeste.domain.enums.OrderStatus;
import br.com.raizer_do_nordeste.domain.exception.NotFoundException;
import br.com.raizer_do_nordeste.domain.model.StockProduct;
import br.com.raizer_do_nordeste.domain.repository.OrderItemRepository;
import br.com.raizer_do_nordeste.domain.repository.OrderRepository;
import br.com.raizer_do_nordeste.domain.repository.StockProductRepository;
import br.com.raizer_do_nordeste.domain.repository.UnitRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.OrderEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.OrderItemEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService implements OrderUseCase {

    private final OrderRepository orderRepository;
    private final OrderItemRepository  orderItemRepository;
    private final UnitRepository unitRepository;
    private final StockProductRepository stockRepository;

    public OrderResponse create(CreateOrderRequest request) {
        unitRepository.findById(request.getUnitId())
                .orElseThrow(() -> new NotFoundException("Unidade não encontrada"));

        BigDecimal total = BigDecimal.ZERO;
        List<OrderItemEntity> items = new ArrayList<>();

        for (OrderItemRequest item : request.getItems()) {

            StockProduct stock = stockRepository
                    .findByProductIdAndUnitId(item.getProductId(), request.getUnitId())
                    .orElseThrow(() -> new NotFoundException("Produto não encontrado"));

            if (!stock.isAvailable()) {
                throw new RuntimeException("Produto indisponível");
            }

            if (stock.getStock() < item.getQuantity()) {
                throw new RuntimeException("Estoque insuficiente");
            }

            total = total.add(
                    stock.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()))
            );

            items.add(OrderItemEntity.builder()
                    .productId(item.getProductId())
                    .quantity(item.getQuantity())
                    .price(stock.getPrice())
                    .build());
        }

        OrderEntity order = orderRepository.create(request, total);

        for (OrderItemEntity item : items) {
            item.setOrder(order);
            orderItemRepository.save(item);

            StockProduct stock = stockRepository
                    .findByProductIdAndUnitId(item.getProductId(), request.getUnitId())
                    .orElseThrow();

            stock.setStock(stock.getStock() - item.getQuantity());
            stockRepository.save(stock);
        }

        return toResponse(order);
    }

    public List<OrderResponse> findAll(RequestChannel requestChannel) {
        return orderRepository.findAll(requestChannel)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public OrderResponse findById(Long id) {
        return toResponse(orderRepository.findById(id));
    }

    public void updateStatus(Long id, OrderStatus status) {
        orderRepository.updateStatus(id, status);
    }

    private OrderResponse toResponse(OrderEntity entity) {
        return OrderResponse.builder()
                .id(entity.getId())
                .requestChannel(entity.getRequestChannel())
                .clientId(entity.getClient() != null ? entity.getClient().getId() : null)
                .unitId(entity.getUnit().getId())
                .status(entity.getStatus())
                .total(entity.getTotal())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
