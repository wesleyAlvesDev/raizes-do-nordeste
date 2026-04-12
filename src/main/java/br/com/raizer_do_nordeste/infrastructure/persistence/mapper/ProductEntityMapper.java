package br.com.raizer_do_nordeste.infrastructure.persistence.mapper;

import br.com.raizer_do_nordeste.domain.model.Product;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.ProductEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductEntityMapper {
    Product toDomain(ProductEntity entity);
    ProductEntity toEntity(Product unit);
}
