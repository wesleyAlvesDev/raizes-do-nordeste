package br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa;

import br.com.raizer_do_nordeste.infrastructure.persistence.entity.UnitEntity;
import org.springframework.data.domain.Range;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UnitJpaRepository extends JpaRepository<UnitEntity, Long> {

    boolean existsById(Long id);
    Optional<UnitEntity> findByCode(int code);
}
