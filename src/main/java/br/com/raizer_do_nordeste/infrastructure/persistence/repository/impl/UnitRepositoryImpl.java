package br.com.raizer_do_nordeste.infrastructure.persistence.repository.impl;

import br.com.raizer_do_nordeste.domain.mapper.UnitMapper;
import br.com.raizer_do_nordeste.domain.model.Unit;
import br.com.raizer_do_nordeste.domain.repository.UnitRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.UnitEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.mapper.UnitEntityMapper;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.UnitJpaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UnitRepositoryImpl implements UnitRepository {

    private final UnitEntityMapper mapper;
    private final UnitJpaRepository unitJpaRepository;

    @Override
    public Unit save(Unit unit) {
        UnitEntity unitEntity = unitJpaRepository.save(mapper.toEntity(unit));
        return mapper.toDomain(unitEntity);
    }

    @Override
    public boolean existsById(Long id) {
        return unitJpaRepository.existsById(id);
    }

    @Override
    public Optional<Unit> findById(Long id) {
        return unitJpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Page<Unit> findAll(Pageable pageable) {
        return unitJpaRepository.findAll(pageable).map(mapper::toDomain);
    }

    @Override
    public Optional<Unit> findByCode(int code) {
        return unitJpaRepository.findByCode(code).map(mapper::toDomain);
    }

    @Override
    public void deleteById(Long id) {
        unitJpaRepository.deleteById(id);
    }
}
