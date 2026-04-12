package br.com.raizer_do_nordeste.infrastructure.persistence.mapper;

import br.com.raizer_do_nordeste.domain.model.Role;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.RoleEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleEntityMapper {
    Role toDomain(RoleEntity entity);

    RoleEntity toEntity(Role user);
}
