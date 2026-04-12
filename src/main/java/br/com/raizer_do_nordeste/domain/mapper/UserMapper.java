package br.com.raizer_do_nordeste.domain.mapper;

import br.com.raizer_do_nordeste.application.dto.associated.RegisterAssociatedInput;
import br.com.raizer_do_nordeste.application.dto.associated.UpdateAssociatedInput;
import br.com.raizer_do_nordeste.application.dto.client.RegisterClientInput;
import br.com.raizer_do_nordeste.application.dto.user.UserOutput;
import br.com.raizer_do_nordeste.domain.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserOutput toResponse(User user);

    User toDomain(UpdateAssociatedInput input);

    User toDomain(RegisterAssociatedInput input);

    User toDomain(RegisterClientInput input);
}
