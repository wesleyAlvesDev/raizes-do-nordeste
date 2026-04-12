package br.com.raizer_do_nordeste.domain.service;

import br.com.raizer_do_nordeste.application.dto.associated.AssociatedOutput;
import br.com.raizer_do_nordeste.application.dto.associated.UpdateAssociatedInput;
import br.com.raizer_do_nordeste.application.dto.associated.RegisterAssociatedInput;
import br.com.raizer_do_nordeste.application.usecase.AssociatedUseCase;
import br.com.raizer_do_nordeste.domain.exception.NotFoundException;
import br.com.raizer_do_nordeste.domain.mapper.AssociatedMapper;
import br.com.raizer_do_nordeste.domain.mapper.UserMapper;
import br.com.raizer_do_nordeste.domain.model.Associated;
import br.com.raizer_do_nordeste.domain.model.Role;
import br.com.raizer_do_nordeste.domain.model.Unit;
import br.com.raizer_do_nordeste.domain.model.User;
import br.com.raizer_do_nordeste.domain.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AssociatedService implements AssociatedUseCase {

    private final UserMapper userMapper;
    private final AssociatedMapper associatedMapper;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UnitRepository unitRepository;
    private final AssociatedRepository associatedRepository;

    @Override
    public Page<AssociatedOutput> findAll(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(associatedMapper::toResponse);
    }

    @Override
    public AssociatedOutput findById(Long id) {
        return userRepository.findById(id)
                .map(associatedMapper::toResponse)
                .orElseThrow(NotFoundException::new);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AssociatedOutput create(RegisterAssociatedInput input) {
        Unit unit = unitRepository.findByCode(input.unitCode())
                .orElseThrow(() -> new NotFoundException(
                        "Unidade com o id: " + input.unitCode() + " não foi encontrada"));

        User user = userMapper.toDomain(input);
        user.setPasswordHash(passwordEncoder.encode(input.password()));
        user.setRoles(getRole(input.role()));
        user.setActive(input.active());

        user = userRepository.save(user);

        Associated associated = new  Associated();
        associated.setUserId(user.getId());
        associated.setUnitId(unit.getId());

        associatedRepository.save(associated);

        return associatedMapper.toResponse(user);
    }

    @Override
    public AssociatedOutput update(Long id, UpdateAssociatedInput input) {
        Unit unit = unitRepository.findByCode(input.unitCode())
                .orElseThrow(() -> new NotFoundException(
                        "Unidade com o id: " + input.unitCode() + " não foi encontrada"));

        Associated associated = associatedRepository.findById(id)
                .map(a -> {
                    a.setUnitId(unit.getId());
                    return a;
                })
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        User user = userRepository.findById(associated.getUserId())
                .map(u -> {
                    u.setName(input.name());
                    u.setEmail(input.email());
                    u.setPasswordHash(passwordEncoder.encode(input.password()));
                    u.setActive(input.active());
                    u.setRoles(getRole(input.role()));
                    return u;
                })
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        userRepository.save(user);

        associatedRepository.save(associated);

        return associatedMapper.toResponse(user);
    }

    @Override
    public void delete(Long id) {
        if (!associatedRepository.existsById(id)) {
            throw new NotFoundException(id.toString());
        }

        associatedRepository.deleteById(id);
        userRepository.deleteById(id);
    }

    private Set<Role> getRole(String roleName) {
        return roleRepository.findByName(roleName)
                .map(Set::of)
                .orElseThrow(() -> new NotFoundException("Role " + roleName + " não encontrada"));
    }
}
