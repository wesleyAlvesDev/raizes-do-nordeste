package br.com.raizer_do_nordeste.domain.mapper;

import br.com.raizer_do_nordeste.application.dto.stock_product.RegisterStockProductInput;
import br.com.raizer_do_nordeste.application.dto.stock_product.StockProductOutput;
import br.com.raizer_do_nordeste.application.dto.stock_product.UpdateStockProductInput;
import br.com.raizer_do_nordeste.domain.model.StockProduct;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StockProductMapper {
    StockProductOutput toResponse(StockProduct stockProduct);
    StockProduct toDomain(RegisterStockProductInput unit);
    StockProduct toDomain(UpdateStockProductInput input);
}
