package br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa;

import br.com.raizer_do_nordeste.infrastructure.persistence.entity.LoyaltyAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoyaltyAccountJpaRepository extends JpaRepository<LoyaltyAccountEntity, Long> {
}
