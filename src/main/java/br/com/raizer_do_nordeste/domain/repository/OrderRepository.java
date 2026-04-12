package br.com.raizer_do_nordeste.domain.repository;

import br.com.raizer_do_nordeste.application.dto.order.CreateOrderRequest;
import br.com.raizer_do_nordeste.domain.enums.RequestChannel;
import br.com.raizer_do_nordeste.domain.enums.OrderStatus;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.OrderEntity;

import java.math.BigDecimal;
import java.util.List;

public interface OrderRepository {
    OrderEntity create(CreateOrderRequest request, BigDecimal total);

    List<OrderEntity> findAll(RequestChannel requestChannel);

    OrderEntity findById(Long id);

    void updateStatus(Long id, OrderStatus status);
}
