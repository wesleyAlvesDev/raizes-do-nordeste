package br.com.raizer_do_nordeste.domain.repository;

import br.com.raizer_do_nordeste.domain.model.StockProduct;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface StockProductRepository {
    StockProduct save(StockProduct unit);

    void deleteById(Long id);

    boolean existsById(Long id);

    Optional<StockProduct> findById(Long id);

    Page<StockProduct> findAll(Pageable pageable);

    Page<StockProduct> findByUnitId(Long id, Pageable pageable);

    Optional<StockProduct> findByProductIdAndUnitId(Long productId, Long unitId);
}
