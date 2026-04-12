package br.com.raizer_do_nordeste.api.resources;

import br.com.raizer_do_nordeste.api.port.UnitAPI;
import br.com.raizer_do_nordeste.application.dto.unit.RegisterUnitInput;
import br.com.raizer_do_nordeste.application.dto.unit.UnitOutput;
import br.com.raizer_do_nordeste.application.dto.unit.UpdateUnitInput;
import br.com.raizer_do_nordeste.application.usecase.UnitUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UnitController implements UnitAPI {

    private final UnitUseCase unitUseCase;

    @Override
    public ResponseEntity<Page<UnitOutput>> findAll(Pageable pageable) {
        return ResponseEntity.ok(unitUseCase.findAll(pageable));
    }

    @Override
    public ResponseEntity<UnitOutput> findById(Long id) {
        return ResponseEntity.ok(unitUseCase.findById(id));
    }

    @Override
    public ResponseEntity<UnitOutput> create(RegisterUnitInput input) {
        return ResponseEntity.status(201).body(unitUseCase.create(input));
    }

    @Override
    public ResponseEntity<UnitOutput> update(Long id, UpdateUnitInput input) {
        return ResponseEntity.ok(unitUseCase.update(id, input));
    }

    @Override
    public ResponseEntity<Void> delete(Long id) {
        unitUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
