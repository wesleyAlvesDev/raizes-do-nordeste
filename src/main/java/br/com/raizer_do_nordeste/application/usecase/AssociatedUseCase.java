package br.com.raizer_do_nordeste.application.usecase;

import br.com.raizer_do_nordeste.application.dto.associated.AssociatedOutput;
import br.com.raizer_do_nordeste.application.dto.associated.UpdateAssociatedInput;
import br.com.raizer_do_nordeste.application.dto.associated.RegisterAssociatedInput;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AssociatedUseCase {
    Page<AssociatedOutput> findAll(Pageable pageable);
    AssociatedOutput findById(Long id);
    AssociatedOutput create(RegisterAssociatedInput input);
    AssociatedOutput update(Long id, UpdateAssociatedInput input);
    void delete(Long id);
}
