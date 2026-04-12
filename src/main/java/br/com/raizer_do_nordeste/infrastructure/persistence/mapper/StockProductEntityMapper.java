package br.com.raizer_do_nordeste.infrastructure.persistence.mapper;

import br.com.raizer_do_nordeste.domain.model.StockProduct;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.ProductEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.StockProductEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.UnitEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StockProductEntityMapper {

    @Mapping(target = "unitId", source = "unit.id")
    @Mapping(target = "productId", source = "product.id")
    StockProduct toDomain(StockProductEntity entity);

    @Mapping(target = "unit", source = "unitId")
    @Mapping(target = "product", source = "productId")
    @Mapping(target = "createdAt", ignore = true)
    StockProductEntity toEntity(StockProduct stockProduct);

    default Long map(UnitEntity unit) {
        return unit != null ? unit.getId() : null;
    }

    default UnitEntity map(Long id) {
        if (id == null) return null;
        UnitEntity unit = new UnitEntity();
        unit.setId(id);
        return unit;
    }

    default Long map(ProductEntity product) {
        return product != null ? product.getId() : null;
    }

    default ProductEntity mapProduct(Long id) {
        if (id == null) return null;
        ProductEntity product = new ProductEntity();
        product.setId(id);
        return product;
    }

}
