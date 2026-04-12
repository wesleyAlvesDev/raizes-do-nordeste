package br.com.raizer_do_nordeste.infrastructure.persistence.mapper;

import br.com.raizer_do_nordeste.domain.model.Client;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.ClientEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClientEntityMapper {
    @Mapping(target = "userId", source = "user.id")
    Client toDomain(ClientEntity entity);

    @Mapping(target = "user.id", source = "userId")
    ClientEntity toEntity(Client user);
}
