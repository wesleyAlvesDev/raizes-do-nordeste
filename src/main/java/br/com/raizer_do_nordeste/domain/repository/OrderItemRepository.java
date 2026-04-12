package br.com.raizer_do_nordeste.domain.repository;

import br.com.raizer_do_nordeste.infrastructure.persistence.entity.OrderItemEntity;

public interface OrderItemRepository {
    void save(OrderItemEntity item);
}
