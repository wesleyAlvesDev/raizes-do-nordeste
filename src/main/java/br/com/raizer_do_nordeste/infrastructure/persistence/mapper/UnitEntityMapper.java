package br.com.raizer_do_nordeste.infrastructure.persistence.mapper;


import br.com.raizer_do_nordeste.domain.model.Unit;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.UnitEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UnitEntityMapper {
    Unit toDomain(UnitEntity entity);
    UnitEntity toEntity(Unit unit);
}