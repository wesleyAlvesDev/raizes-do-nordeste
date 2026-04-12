package br.com.raizer_do_nordeste.application.usecase;

import br.com.raizer_do_nordeste.application.dto.unit.RegisterUnitInput;
import br.com.raizer_do_nordeste.application.dto.unit.UnitOutput;
import br.com.raizer_do_nordeste.application.dto.unit.UpdateUnitInput;
import br.com.raizer_do_nordeste.domain.model.Unit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UnitUseCase {
    UnitOutput create(RegisterUnitInput unit);
    Page<UnitOutput> findAll(Pageable pageable);
    UnitOutput findById(Long id);
    UnitOutput update(Long id, UpdateUnitInput updated);
    void delete(Long id);
}
