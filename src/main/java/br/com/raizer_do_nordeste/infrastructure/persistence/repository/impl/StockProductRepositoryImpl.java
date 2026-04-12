package br.com.raizer_do_nordeste.infrastructure.persistence.repository.impl;

import br.com.raizer_do_nordeste.domain.model.StockProduct;
import br.com.raizer_do_nordeste.domain.repository.StockProductRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.StockProductEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.mapper.StockProductEntityMapper;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.StockProductJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class StockProductRepositoryImpl implements StockProductRepository {

    private final StockProductEntityMapper mapper;
    private final StockProductJpaRepository repository;

    @Override
    public StockProduct save(StockProduct unit) {
        StockProductEntity stockProductEntity = repository.save(mapper.toEntity(unit));
        return mapper.toDomain(stockProductEntity);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }

    @Override
    public Optional<StockProduct> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Page<StockProduct> findAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toDomain);
    }

    @Override
    public Page<StockProduct> findByUnitId(Long id, Pageable pageable) {
        return repository.findByUnitId(id, pageable)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<StockProduct> findByProductIdAndUnitId(Long productId, Long unitId) {
        return repository.findByProductIdAndUnitId(productId, unitId).map(mapper::toDomain);
    }
}
