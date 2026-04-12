package br.com.raizer_do_nordeste.application.dto.user;

import br.com.raizer_do_nordeste.application.dto.unit.UnitOutput;
import br.com.raizer_do_nordeste.domain.model.Role;

import java.util.Set;

public record UserOutput(
    Long id,
    String name,
    String email,
    String cpf,
    Set<Role> roles,
    boolean active
) {
}
