package br.com.raizer_do_nordeste.infrastructure.persistence.repository.impl;

import br.com.raizer_do_nordeste.domain.repository.OrderItemRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.OrderItemEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.OrderItemJpaRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.OrderJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class OrderItemRepositoryImpl implements OrderItemRepository {

    private final OrderItemJpaRepository repository;

    @Override
    public void save(OrderItemEntity item) {
        repository.save(item);
    }
}
