package br.com.raizer_do_nordeste.domain.repository;

import br.com.raizer_do_nordeste.infrastructure.persistence.entity.PaymentEntity;

import java.util.Optional;

public interface PaymentRepository {
    Optional<PaymentEntity> findByOrderId(Long orderId);

    void save(PaymentEntity payment);
}
