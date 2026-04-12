package br.com.raizer_do_nordeste.domain.service;

import br.com.raizer_do_nordeste.application.dto.client.ClientView;
import br.com.raizer_do_nordeste.application.dto.client.RegisterClientInput;
import br.com.raizer_do_nordeste.application.dto.client.UpdateClientInput;
import br.com.raizer_do_nordeste.application.dto.client.ClientOutput;
import br.com.raizer_do_nordeste.application.usecase.ClientUseCase;
import br.com.raizer_do_nordeste.domain.enums.ConsentType;
import br.com.raizer_do_nordeste.domain.exception.AlreadyExistsException;
import br.com.raizer_do_nordeste.domain.exception.NotFoundException;
import br.com.raizer_do_nordeste.domain.mapper.ClientMapper;
import br.com.raizer_do_nordeste.domain.mapper.UserMapper;
import br.com.raizer_do_nordeste.domain.model.Client;
import br.com.raizer_do_nordeste.domain.model.Role;
import br.com.raizer_do_nordeste.domain.model.User;
import br.com.raizer_do_nordeste.domain.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class ClientService implements ClientUseCase {

    public static final String CLIENTE = "CLIENTE";
    private final UserMapper userMapper;
    private final ClientMapper clientMapper;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ClientRepository clientRepository;
    private final UserConsentService userConsentService;

    @Override
    public ClientOutput findById(Long id) {
        return clientRepository.findByIdView(id)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));
    }

    @Override
    public Page<ClientOutput> findAll(Pageable pageable) {
        return clientRepository.findAllView(pageable);
    }

    @Override
    public ClientOutput create(RegisterClientInput input) {
        if (!input.acceptLgpd()) {
            throw new RuntimeException("LGPD obrigatório");
        }

        if (userRepository.findByEmail(input.email()).isPresent()) {
            throw new AlreadyExistsException("Email já cadastrado");
        }

        User user = userMapper.toDomain(input);
        user.setPasswordHash(passwordEncoder.encode(input.password()));
        user.setRoles(getClientRole());
        user.setActive(true);

        user = userRepository.save(user);

        Client client = new Client();
        client.setUserId(user.getId());
        client.setPhone(input.phone());
        client.setStreet(input.street());
        client.setNumber(input.number());
        client.setComplement(input.complement());
        client.setNeighborhood(input.neighborhood());
        client.setCity(input.city());
        client.setState(input.state());
        client.setZipCode(input.zipCode());

        client = clientRepository.save(client);

        userConsentService.giveConsent(user, ConsentType.LGPD, "v1.0");

        if (input.acceptMarketing()) {
            userConsentService.giveConsent(user, ConsentType.MARKETING, "v1.0");
        }

        return findById(client.getId());
    }

    @Override
    public ClientOutput update(Long id, UpdateClientInput input) {
        if (!input.acceptLgpd()) {
            throw new RuntimeException("LGPD obrigatório");
        }

        Client client = clientRepository.findById(id)
                .map(c -> {
                    c.setPhone(input.phone());
                    c.setStreet(input.street());
                    c.setNumber(input.number());
                    c.setComplement(input.complement());
                    c.setNeighborhood(input.neighborhood());
                    c.setCity(input.city());
                    c.setState(input.state());
                    c.setZipCode(input.zipCode());
                    return c;
                })
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        User user = userRepository.findById(client.getUserId())
                .map(u -> {
                    u.setName(input.name());
                    u.setEmail(input.email());
                    u.setPasswordHash(passwordEncoder.encode(input.password()));
                    return u;
                })
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        userRepository.save(user);

        return findById(client.getId());
    }

    @Override
    public void delete(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new NotFoundException(id.toString());
        }

        clientRepository.deleteById(id);
        userRepository.deleteById(id);
    }

    private Set<Role> getClientRole() {
        return roleRepository.findByName(CLIENTE)
                .map(Set::of)
                .orElseThrow(() -> new NotFoundException("Role " + CLIENTE.toLowerCase() + " não encontrada"));
    }
}
