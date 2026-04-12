package br.com.raizer_do_nordeste.application.usecase;

import br.com.raizer_do_nordeste.application.dto.client.ClientOutput;
import br.com.raizer_do_nordeste.application.dto.client.ClientView;
import br.com.raizer_do_nordeste.application.dto.client.RegisterClientInput;
import br.com.raizer_do_nordeste.application.dto.client.UpdateClientInput;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ClientUseCase {
    ClientOutput findById(Long id);
    Page<ClientOutput> findAll(Pageable pageable);
    ClientOutput create(RegisterClientInput input);
    ClientOutput update(Long id, UpdateClientInput input);
    void delete(Long id);
}
