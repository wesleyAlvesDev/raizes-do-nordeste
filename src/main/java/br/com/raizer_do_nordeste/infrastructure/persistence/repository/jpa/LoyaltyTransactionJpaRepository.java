package br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa;

import br.com.raizer_do_nordeste.infrastructure.persistence.entity.LoyaltyTransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoyaltyTransactionJpaRepository extends JpaRepository<LoyaltyTransactionEntity, Long> {
    List<LoyaltyTransactionEntity> findByClientId(Long clientId);
}
