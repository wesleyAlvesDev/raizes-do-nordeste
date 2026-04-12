package br.com.raizer_do_nordeste.infrastructure.persistence.repository.impl;

import br.com.raizer_do_nordeste.domain.enums.ConsentType;
import br.com.raizer_do_nordeste.domain.model.UserConsent;
import br.com.raizer_do_nordeste.domain.repository.UserConsentRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.UserConsentEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.UserEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.mapper.UserConsentMapper;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.UserConsentJpaRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserConsentRepositoryImpl implements UserConsentRepository {

    private final EntityManager entityManager;
    private final UserConsentMapper userConsentMapper;
    private final UserConsentJpaRepository userConsentJpaRepository;

    @Override
    public void save(UserConsent consent) {
        UserConsentEntity entity = userConsentMapper.toEntity(consent);
        entity.setUser(entityManager.getReference(UserEntity.class, consent.getUserId()));
        userConsentJpaRepository.save(entity);
    }

    @Override
    public Optional<UserConsent> findActiveConsent(Long userId, ConsentType type) {
        return userConsentJpaRepository.findActiveConsent(userId, type).map(userConsentMapper::toDomain);
    }
}
