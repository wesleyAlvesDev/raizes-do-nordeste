package br.com.raizer_do_nordeste.domain.mapper;

import br.com.raizer_do_nordeste.application.dto.associated.AssociatedOutput;
import br.com.raizer_do_nordeste.application.dto.associated.UpdateAssociatedInput;
import br.com.raizer_do_nordeste.application.dto.associated.RegisterAssociatedInput;
import br.com.raizer_do_nordeste.domain.model.Associated;
import br.com.raizer_do_nordeste.domain.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AssociatedMapper {

    @Mapping(target = "id", source = "user.id")
    @Mapping(target = "name", source = "user.name")
    @Mapping(target = "email", source = "user.email")
    @Mapping(target = "cpf", source = "user.cpf")
    @Mapping(target = "roles", source = "user.roles")
    @Mapping(target = "active", source = "user.active")
    @Mapping(target = "createdAt", source = "user.createdAt")
    @Mapping(target = "updatedAt", source = "user.updatedAt")
    @Mapping(target = "unitId", source = "user.unitId")
    AssociatedOutput toResponse(User user);

    Associated toDomain(RegisterAssociatedInput unit);

    @Mapping(target = "id", ignore = true)
    Associated toDomain(UpdateAssociatedInput unit);
}
