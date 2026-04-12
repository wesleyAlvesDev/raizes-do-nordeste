package br.com.raizer_do_nordeste.infrastructure.persistence.repository.impl;

import br.com.raizer_do_nordeste.application.dto.client.ClientOutput;
import br.com.raizer_do_nordeste.application.dto.client.ClientView;
import br.com.raizer_do_nordeste.domain.model.Client;
import br.com.raizer_do_nordeste.domain.repository.ClientRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.ClientEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.UserEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.mapper.ClientEntityMapper;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.ClientJpaRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ClientRepositoryImpl implements ClientRepository {

    private final EntityManager entityManager;
    private final ClientEntityMapper clientEntityMapper;
    private final ClientJpaRepository clientJpaRepository;

    @Override
    public Optional<Client> findById(Long id) {
        return clientJpaRepository.findById(id).map(clientEntityMapper::toDomain);
    }

    @Override
    public Page<Client> findAll(Pageable pageable) {
        return clientJpaRepository.findAll(pageable).map(clientEntityMapper::toDomain);
    }

    @Override
    public Client save(Client client) {
        ClientEntity clientEntity = clientEntityMapper.toEntity(client);
        clientEntity.setUser(entityManager.getReference(UserEntity.class, client.getUserId()));
        return clientEntityMapper.toDomain(clientJpaRepository.save(clientEntity));
    }

    @Override
    public boolean existsById(Long id) {
        return clientJpaRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        clientJpaRepository.existsById(id);
    }

    @Override
    public Optional<ClientOutput> findByIdView(Long id) {
        return clientJpaRepository.findByIdView(id).map( clientView ->
                new ClientOutput(
                        clientView.getId(),
                        clientView.getName(),
                        clientView.getCpf(),
                        clientView.getEmail(),
                        clientView.getPhone(),
                        clientView.getStreet(),
                        clientView.getNumber(),
                        clientView.getComplement(),
                        clientView.getNeighborhood(),
                        clientView.getCity(),
                        clientView.getState(),
                        clientView.getZipCode(),
                        clientView.getAcceptLgpd(),
                        clientView.getAcceptMarketing()
                ));
    }

    @Override
    public Page<ClientOutput> findAllView(Pageable pageable) {
        return clientJpaRepository.findAllView(pageable).map( clientView ->
                new ClientOutput(
                        clientView.getId(),
                        clientView.getName(),
                        clientView.getCpf(),
                        clientView.getEmail(),
                        clientView.getPhone(),
                        clientView.getStreet(),
                        clientView.getNumber(),
                        clientView.getComplement(),
                        clientView.getNeighborhood(),
                        clientView.getCity(),
                        clientView.getState(),
                        clientView.getZipCode(),
                        clientView.getAcceptLgpd(),
                        clientView.getAcceptMarketing()
                ));
    }
}
