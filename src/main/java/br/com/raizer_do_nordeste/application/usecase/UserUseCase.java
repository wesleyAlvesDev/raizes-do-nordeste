package br.com.raizer_do_nordeste.application.usecase;

import br.com.raizer_do_nordeste.application.dto.associated.RegisterAssociatedInput;
import br.com.raizer_do_nordeste.application.dto.client.RegisterClientInput;
import br.com.raizer_do_nordeste.application.dto.user.UpdateUserInput;
import br.com.raizer_do_nordeste.application.dto.user.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserUseCase {
    UserOutput create(RegisterClientInput input);

    Page<UserOutput> findAll(Pageable pageable);

    UserOutput findById(Long id);

    UserOutput update(Long id, UpdateUserInput input);

    void delete(Long id);

    UserOutput createAssociated(RegisterAssociatedInput input);

}
