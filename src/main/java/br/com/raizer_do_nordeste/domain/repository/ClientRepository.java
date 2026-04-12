package br.com.raizer_do_nordeste.domain.repository;

import br.com.raizer_do_nordeste.application.dto.client.ClientOutput;
import br.com.raizer_do_nordeste.application.dto.client.ClientView;
import br.com.raizer_do_nordeste.domain.model.Client;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ClientRepository {
    Client save(Client client);

    Optional<Client> findById(Long id);

    Page<Client> findAll(Pageable pageable);

    boolean existsById(Long id);

    void deleteById(Long id);

    Optional<ClientOutput> findByIdView(Long id);

    Page<ClientOutput> findAllView(Pageable pageable);
}
