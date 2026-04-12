package br.com.raizer_do_nordeste.domain.mapper;

import br.com.raizer_do_nordeste.application.dto.product.UpdateProductInput;
import br.com.raizer_do_nordeste.application.dto.unit.RegisterUnitInput;
import br.com.raizer_do_nordeste.application.dto.unit.UnitOutput;
import br.com.raizer_do_nordeste.application.dto.unit.UpdateUnitInput;
import br.com.raizer_do_nordeste.domain.model.Unit;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UnitMapper {

    UnitOutput toResponse(Unit unit);

    Unit toDomain(RegisterUnitInput unit);

    Unit toDomain(UpdateUnitInput input);
}
