package br.com.raizer_do_nordeste.domain.mapper;

import br.com.raizer_do_nordeste.application.dto.client.ClientOutput;
import br.com.raizer_do_nordeste.application.dto.client.UpdateClientInput;
import br.com.raizer_do_nordeste.application.dto.client.RegisterClientInput;
import br.com.raizer_do_nordeste.domain.model.Client;
import br.com.raizer_do_nordeste.domain.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    ClientOutput toResponse(Client client);

    Client toDomain(RegisterClientInput client);

    @Mapping(target = "id", ignore = true)
    Client toDomain(UpdateClientInput client);
}
