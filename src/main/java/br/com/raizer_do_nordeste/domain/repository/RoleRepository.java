package br.com.raizer_do_nordeste.domain.repository;

import br.com.raizer_do_nordeste.domain.model.Role;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.RoleEntity;

import java.util.Optional;

public interface RoleRepository {
    Optional<Role> findByName(String usuario);

    void save(RoleEntity role);
}
