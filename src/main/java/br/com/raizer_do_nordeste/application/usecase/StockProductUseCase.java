package br.com.raizer_do_nordeste.application.usecase;

import br.com.raizer_do_nordeste.application.dto.stock_product.RegisterStockProductInput;
import br.com.raizer_do_nordeste.application.dto.stock_product.StockProductOutput;
import br.com.raizer_do_nordeste.application.dto.stock_product.UpdateStockProductInput;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StockProductUseCase {
    StockProductOutput create(RegisterStockProductInput input);
    Page<StockProductOutput> findAll(Pageable pageable);
    StockProductOutput findById(Long id);
    Page<StockProductOutput> findByUnitId(Long id,  Pageable pageable);
    StockProductOutput update(Long id, UpdateStockProductInput input);
    void delete(Long id);
}
