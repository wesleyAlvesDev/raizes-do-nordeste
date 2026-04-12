package br.com.raizer_do_nordeste.domain.service;

import br.com.raizer_do_nordeste.application.dto.unit.RegisterUnitInput;
import br.com.raizer_do_nordeste.application.dto.unit.UnitOutput;
import br.com.raizer_do_nordeste.application.dto.unit.UpdateUnitInput;
import br.com.raizer_do_nordeste.application.usecase.UnitUseCase;
import br.com.raizer_do_nordeste.domain.exception.AlreadyExistsException;
import br.com.raizer_do_nordeste.domain.exception.NotFoundException;
import br.com.raizer_do_nordeste.domain.mapper.UnitMapper;
import br.com.raizer_do_nordeste.domain.model.Unit;
import br.com.raizer_do_nordeste.domain.repository.UnitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UnitService implements UnitUseCase {

    private final UnitMapper mapper;
    private final UnitRepository unitRepository;

    @Override
    public UnitOutput create(RegisterUnitInput registerUnitInput) {

        unitRepository.findByCode(registerUnitInput.code())
                .ifPresent(u -> {
                    throw new AlreadyExistsException("Unidade já existe");
                });

        Unit unit = mapper.toDomain(registerUnitInput);
        return mapper.toResponse(unitRepository.save(unit));
    }

    @Override
    public UnitOutput findById(Long id) {
        return mapper.toResponse(
                unitRepository.findById(id)
                        .orElseThrow(() -> new NotFoundException("Unidade não encontrada"))
        );
    }

    @Override
    public Page<UnitOutput> findAll(Pageable pageable) {
        return unitRepository.findAll(pageable)
                .map(mapper::toResponse);
    }

    @Override
    public UnitOutput update(Long id, UpdateUnitInput input) {

        Unit entity = unitRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Unidade não encontrada"));

        entity = mapper.toDomain(input);
        entity.setId(id);

        return mapper.toResponse(unitRepository.save(entity));
    }

    @Override
    public void delete(Long id) {

        if (!unitRepository.existsById(id)) {
            throw new NotFoundException("Unidade não encontrada");
        }

        unitRepository.deleteById(id);
    }
}
