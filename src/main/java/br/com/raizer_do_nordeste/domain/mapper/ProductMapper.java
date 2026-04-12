package br.com.raizer_do_nordeste.domain.mapper;

import br.com.raizer_do_nordeste.application.dto.product.ProductOutput;
import br.com.raizer_do_nordeste.application.dto.product.RegisterProductInput;
import br.com.raizer_do_nordeste.application.dto.product.UpdateProductInput;
import br.com.raizer_do_nordeste.domain.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductOutput toResponse(Product unit);
    Product toDomain(RegisterProductInput unit);

    @Mapping(target = "id", ignore = true)
    Product toDomain(UpdateProductInput unit);
}
