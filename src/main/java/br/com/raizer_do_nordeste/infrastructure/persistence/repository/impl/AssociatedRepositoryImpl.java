package br.com.raizer_do_nordeste.infrastructure.persistence.repository.impl;

import br.com.raizer_do_nordeste.domain.model.Associated;
import br.com.raizer_do_nordeste.domain.repository.AssociatedRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.AssociatedEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.UnitEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.UserEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.mapper.AssociatedEntityMapper;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.AssociatedJpaRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AssociatedRepositoryImpl implements AssociatedRepository {

    private final EntityManager  entityManager;
    private final AssociatedEntityMapper associatedEntityMapper;
    private final AssociatedJpaRepository associatedJpaRepository;

    @Override
    public Page<Associated> findAll(Pageable pageable) {
        return associatedJpaRepository.findAll(pageable).map(associatedEntityMapper::toDomain);
    }

    @Override
    public Optional<Associated> findById(Long id) {
        return associatedJpaRepository.findById(id).map(associatedEntityMapper::toDomain);
    }

    @Override
    public Associated save(Associated associated) {
        AssociatedEntity associatedEntity = associatedEntityMapper.toEntity(associated);
        associatedEntity.setUser(entityManager.getReference(UserEntity.class, associated.getUserId()));
        associatedEntity.setUnit(entityManager.getReference(UnitEntity.class, associated.getUnitId()));
        return associatedEntityMapper.toDomain(associatedJpaRepository.save(associatedEntity));
    }

    @Override
    public void deleteById(Long id) {
        associatedJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return  associatedJpaRepository.existsById(id);
    }
}
