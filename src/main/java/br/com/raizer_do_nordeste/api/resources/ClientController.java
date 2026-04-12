package br.com.raizer_do_nordeste.api.resources;

import br.com.raizer_do_nordeste.api.port.ClientAPI;
import br.com.raizer_do_nordeste.application.dto.client.ClientOutput;
import br.com.raizer_do_nordeste.application.dto.client.ClientView;
import br.com.raizer_do_nordeste.application.dto.client.RegisterClientInput;
import br.com.raizer_do_nordeste.application.dto.client.UpdateClientInput;
import br.com.raizer_do_nordeste.application.usecase.ClientUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ClientController implements ClientAPI {


    private final ClientUseCase userUseCase;

    @Override
    public ResponseEntity<Page<ClientOutput>> findAll(Pageable pageable) {
        return ResponseEntity.ok(userUseCase.findAll(pageable));
    }

    @Override
    public ResponseEntity<ClientOutput> findById(Long id) {
        return ResponseEntity.ok(userUseCase.findById(id));
    }

    @Override
    public ResponseEntity<ClientOutput> create(@RequestBody RegisterClientInput input) {
        return ResponseEntity.status(201).body(userUseCase.create(input));
    }

    @Override
    public ResponseEntity<ClientOutput> update(Long id, @RequestBody UpdateClientInput input) {
        return ResponseEntity.ok(userUseCase.update(id, input));
    }

    @Override
    public ResponseEntity<Void> delete(Long id) {
        userUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
