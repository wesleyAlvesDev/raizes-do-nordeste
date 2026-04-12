package br.com.raizer_do_nordeste.application.usecase;

import br.com.raizer_do_nordeste.application.dto.product.ProductOutput;
import br.com.raizer_do_nordeste.application.dto.product.RegisterProductInput;
import br.com.raizer_do_nordeste.application.dto.product.UpdateProductInput;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductUseCase {
    ProductOutput create(RegisterProductInput input);
    Page<ProductOutput> findAll(Pageable pageable);
    ProductOutput findById(Long id);
    ProductOutput update(Long id, UpdateProductInput input);
    void delete(Long id);
}
