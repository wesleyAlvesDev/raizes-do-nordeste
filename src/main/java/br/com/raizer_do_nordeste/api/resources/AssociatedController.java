package br.com.raizer_do_nordeste.api.resources;

import br.com.raizer_do_nordeste.api.port.AssociatedAPI;
import br.com.raizer_do_nordeste.application.dto.associated.AssociatedOutput;
import br.com.raizer_do_nordeste.application.dto.associated.UpdateAssociatedInput;
import br.com.raizer_do_nordeste.application.dto.associated.RegisterAssociatedInput;
import br.com.raizer_do_nordeste.application.usecase.AssociatedUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AssociatedController implements AssociatedAPI {

    private final AssociatedUseCase userUseCase;

    @Override
    public ResponseEntity<Page<AssociatedOutput>> findAll(Pageable pageable) {
        return ResponseEntity.ok(userUseCase.findAll(pageable));
    }

    @Override
    public ResponseEntity<AssociatedOutput> findById(Long id) {
        return ResponseEntity.ok(userUseCase.findById(id));
    }

    @Override
    public ResponseEntity<AssociatedOutput> create(RegisterAssociatedInput input) {
        return ResponseEntity.status(201).body(userUseCase.create(input));
    }

    @Override
    public ResponseEntity<AssociatedOutput> update(Long id, @RequestBody UpdateAssociatedInput input) {
        return ResponseEntity.ok(userUseCase.update(id, input));
    }

    @Override
    public ResponseEntity<Void> delete(Long id) {
        userUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
