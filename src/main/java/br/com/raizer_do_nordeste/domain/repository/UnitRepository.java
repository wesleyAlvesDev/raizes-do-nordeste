package br.com.raizer_do_nordeste.domain.repository;

import br.com.raizer_do_nordeste.domain.model.Unit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface UnitRepository {
    Unit save(Unit unit);

    void deleteById(Long id);

    boolean existsById(Long id);

    Optional<Unit> findById(Long id);

    Page<Unit> findAll(Pageable pageable);

    Optional<Unit> findByCode(int code);
}
