package br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa;

import br.com.raizer_do_nordeste.infrastructure.persistence.entity.StockProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface StockProductJpaRepository extends JpaRepository<StockProductEntity, Long> {
    Optional<StockProductEntity> findByProductIdAndUnitId(Long productId, Long unitId);
    Page<StockProductEntity> findByUnitId(Long id, Pageable pageable);
}
