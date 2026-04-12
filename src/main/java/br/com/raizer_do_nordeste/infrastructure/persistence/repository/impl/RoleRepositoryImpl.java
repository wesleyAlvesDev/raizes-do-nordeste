package br.com.raizer_do_nordeste.infrastructure.persistence.repository.impl;

import br.com.raizer_do_nordeste.domain.model.Role;
import br.com.raizer_do_nordeste.domain.repository.RoleRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.RoleEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.mapper.RoleEntityMapper;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.RoleJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RoleRepositoryImpl implements RoleRepository {

    private final RoleEntityMapper roleEntityMapper;
    private final RoleJpaRepository roleJpaRepository;

    @Override
    public Optional<Role> findByName(String name) {
        return roleJpaRepository.findByName(name).map(roleEntityMapper::toDomain);
    }

    @Override
    public void save(RoleEntity role) {
        roleJpaRepository.save(role);
    }
}
