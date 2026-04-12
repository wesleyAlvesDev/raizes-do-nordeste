package br.com.raizer_do_nordeste.domain.repository;

import br.com.raizer_do_nordeste.domain.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ProductRepository {
    Product save(Product product);

    void deleteById(Long id);

    boolean existsById(Long id);

    Optional<Product> findById(Long id);

    Page<Product> findAll(Pageable pageable);

    Optional<Product> findByCode(long code);
}
