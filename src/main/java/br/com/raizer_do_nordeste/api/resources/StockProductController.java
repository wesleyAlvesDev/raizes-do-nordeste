package br.com.raizer_do_nordeste.api.resources;

import br.com.raizer_do_nordeste.api.port.StockProductAPI;
import br.com.raizer_do_nordeste.application.dto.stock_product.RegisterStockProductInput;
import br.com.raizer_do_nordeste.application.dto.stock_product.StockProductOutput;
import br.com.raizer_do_nordeste.application.dto.stock_product.UpdateStockProductInput;
import br.com.raizer_do_nordeste.application.usecase.StockProductUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class StockProductController implements StockProductAPI {

    private final StockProductUseCase stockProductUseCase;

    @Override
    public ResponseEntity<Page<StockProductOutput>> findAll(Pageable pageable) {
        return ResponseEntity.ok(stockProductUseCase.findAll(pageable));
    }

    @Override
    public ResponseEntity<StockProductOutput> findById(Long id) {
        return ResponseEntity.ok(stockProductUseCase.findById(id));
    }

    @Override
    public ResponseEntity<Page<StockProductOutput>> findByUnitId(Long id, Pageable pageable) {
        return ResponseEntity.ok(stockProductUseCase.findByUnitId(id, pageable));
    }

    @Override
    public ResponseEntity<StockProductOutput> create(RegisterStockProductInput input) {
        return ResponseEntity.status(201).body(stockProductUseCase.create(input));
    }

    @Override
    public ResponseEntity<StockProductOutput> update(Long id, UpdateStockProductInput input) {
        return ResponseEntity.ok(stockProductUseCase.update(id, input));
    }

    @Override
    public ResponseEntity<Void> delete(Long id) {
        stockProductUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
