package br.com.raizer_do_nordeste.domain.repository;

import br.com.raizer_do_nordeste.domain.model.Associated;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.AssociatedEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface AssociatedRepository {
    Associated save(Associated associated);

    void deleteById(Long id);

    boolean existsById(Long id);

    Page<Associated> findAll(Pageable pageable);

    Optional<Associated> findById(Long id);
}
