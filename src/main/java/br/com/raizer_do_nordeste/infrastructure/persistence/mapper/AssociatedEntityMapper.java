package br.com.raizer_do_nordeste.infrastructure.persistence.mapper;

import br.com.raizer_do_nordeste.domain.model.Associated;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.AssociatedEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AssociatedEntityMapper {
    @Mapping(target = "unitId", source = "unit.id")
    @Mapping(target = "userId", source = "user.id")
    Associated toDomain(AssociatedEntity entity);

    @Mapping(target = "unit.id ", source = "unitId")
    @Mapping(target = "user.id ", source = "userId")
    AssociatedEntity toEntity(Associated user);
}
