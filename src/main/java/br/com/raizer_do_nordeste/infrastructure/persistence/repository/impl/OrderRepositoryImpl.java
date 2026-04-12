package br.com.raizer_do_nordeste.infrastructure.persistence.repository.impl;

import br.com.raizer_do_nordeste.application.dto.order.CreateOrderRequest;
import br.com.raizer_do_nordeste.domain.enums.RequestChannel;
import br.com.raizer_do_nordeste.domain.enums.OrderStatus;
import br.com.raizer_do_nordeste.domain.exception.NotFoundException;
import br.com.raizer_do_nordeste.domain.repository.OrderRepository;
import br.com.raizer_do_nordeste.domain.repository.StockProductRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.ClientEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.OrderEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.UnitEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.ClientJpaRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.OrderItemJpaRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.OrderJpaRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.UnitJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class OrderRepositoryImpl implements OrderRepository {

    private final ClientJpaRepository clientJpaRepository;
    private final UnitJpaRepository unitJpaRepository;
    private final OrderJpaRepository  repository;

    @Override
    public OrderEntity create(CreateOrderRequest request, BigDecimal total) {

        validateChannelRules(request);

        ClientEntity clientEntity = null;
        UnitEntity unitEntity = null;

        if (request.getClientId() != null) {
            clientEntity = clientJpaRepository.findById(request.getClientId())
                    .orElseThrow(() -> new NotFoundException("Cliente não encontrado"));
        }

        if (request.getUnitId() != null) {
            unitEntity = unitJpaRepository.findById(request.getUnitId())
                    .orElseThrow(() -> new NotFoundException("Unidade não encontrado"));
        }

        OrderEntity entity = OrderEntity.builder()
                .requestChannel(request.getRequestChannel())
                .status(OrderStatus.CREATED)
                .total(total)
                .client(clientEntity)
                .unit(unitEntity)
                .build();

        return repository.save(entity);
    }

    @Override
    public List<OrderEntity> findAll(RequestChannel requestChannel) {
        if (requestChannel != null) {
            return repository.findByRequestChannel(requestChannel);
        }
        return repository.findAll();
    }

    @Override
    public OrderEntity findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    }

    @Override
    public void updateStatus(Long id, OrderStatus status) {
        OrderEntity order = findById(id);
        order.setStatus(status);
        repository.save(order);
    }

    private void validateChannelRules(CreateOrderRequest request) {
        RequestChannel channel = request.getRequestChannel();

        if ((channel == RequestChannel.APP || channel == RequestChannel.WEB)
                && request.getClientId() == null) {
            throw new RuntimeException("Cliente é obrigatório para APP e WEB");
        }

        if (request.getUnitId() == null) {
            throw new RuntimeException("Unidade é obrigatória");
        }
    }

}
