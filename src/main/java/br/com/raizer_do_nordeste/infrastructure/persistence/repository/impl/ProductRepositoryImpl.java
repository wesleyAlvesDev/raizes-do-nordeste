package br.com.raizer_do_nordeste.infrastructure.persistence.repository.impl;

import br.com.raizer_do_nordeste.domain.model.Product;
import br.com.raizer_do_nordeste.domain.repository.ProductRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.ProductEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.mapper.ProductEntityMapper;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.ProductJpaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryImpl implements ProductRepository {

    private final ProductEntityMapper mapper;
    private final ProductJpaRepository productJpaRepository;

    @Override
    public Product save(Product unit) {
        ProductEntity unitEntity = productJpaRepository.save(mapper.toEntity(unit));
        return mapper.toDomain(unitEntity);
    }

    @Override
    public boolean existsById(Long id) {
        return productJpaRepository.existsById(id);
    }

    @Override
    @Transactional
    public Optional<Product> findById(Long id) {
        return productJpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Page<Product> findAll(Pageable pageable) {
        return productJpaRepository.findAll(pageable).map(mapper::toDomain);
    }

    @Override
    public Optional<Product> findByCode(long code) {
        return productJpaRepository.findByCode(code).map(mapper::toDomain);
    }

    @Override
    public void deleteById(Long id) {
        productJpaRepository.deleteById(id);
    }
}
