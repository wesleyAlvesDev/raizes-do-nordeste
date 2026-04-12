package br.com.raizer_do_nordeste.api.resources;

import br.com.raizer_do_nordeste.api.port.ProductAPI;
import br.com.raizer_do_nordeste.application.dto.product.ProductOutput;
import br.com.raizer_do_nordeste.application.dto.product.RegisterProductInput;
import br.com.raizer_do_nordeste.application.dto.product.UpdateProductInput;
import br.com.raizer_do_nordeste.application.usecase.ProductUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ProductController implements ProductAPI {

    private final ProductUseCase  productUseCase;

    @Override
    public ResponseEntity<Page<ProductOutput>> findAll(Pageable pageable) {
        return ResponseEntity.ok(productUseCase.findAll(pageable));
    }

    @Override
    public ResponseEntity<ProductOutput> findById(Long id) {
        return ResponseEntity.ok(productUseCase.findById(id));
    }

    @Override
    public ResponseEntity<ProductOutput> create(RegisterProductInput input) {
        return ResponseEntity.status(201).body(productUseCase.create(input));
    }

    @Override
    public ResponseEntity<ProductOutput> update(Long id, UpdateProductInput input) {
        return ResponseEntity.ok(productUseCase.update(id, input));
    }

    @Override
    public ResponseEntity<Void> delete(Long id) {
        productUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
