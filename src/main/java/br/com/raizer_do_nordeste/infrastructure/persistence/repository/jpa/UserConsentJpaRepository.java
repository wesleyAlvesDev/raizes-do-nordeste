package br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa;

import br.com.raizer_do_nordeste.domain.enums.ConsentType;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.UserConsentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserConsentJpaRepository extends JpaRepository<UserConsentEntity, Long> {

    Optional<UserConsentEntity> findTopByUserIdAndTypeOrderByAcceptedAtDesc(
            Long userId,
            ConsentType type
    );

    @Query("""
        SELECT c FROM UserConsentEntity c
        WHERE c.user.id = :userId
        AND c.type = :type
        AND c.accepted = true
        AND c.revokedAt IS NULL
        ORDER BY c.acceptedAt DESC
    """)
    Optional<UserConsentEntity> findActiveConsent(Long userId, ConsentType type);
}
