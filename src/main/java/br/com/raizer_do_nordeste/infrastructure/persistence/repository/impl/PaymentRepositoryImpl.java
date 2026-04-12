package br.com.raizer_do_nordeste.infrastructure.persistence.repository.impl;

import br.com.raizer_do_nordeste.domain.repository.PaymentRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.PaymentEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.PaymentJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PaymentRepositoryImpl implements PaymentRepository {

    private final PaymentJpaRepository paymentJpaRepository;

    @Override
    public Optional<PaymentEntity> findByOrderId(Long orderId) {
        return paymentJpaRepository.findByOrderId(orderId);
    }

    @Override
    public void save(PaymentEntity payment) {
        paymentJpaRepository.save(payment);
    }
}
