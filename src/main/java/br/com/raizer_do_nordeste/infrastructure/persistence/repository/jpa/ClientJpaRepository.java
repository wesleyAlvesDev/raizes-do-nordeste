package br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa;

import br.com.raizer_do_nordeste.application.dto.client.ClientOutput;
import br.com.raizer_do_nordeste.application.dto.client.ClientView;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.ClientEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientJpaRepository extends JpaRepository<ClientEntity, Long> {

    @Query(value = """
                    select
                        u.id,
                        u.name,
                        u.cpf,
                        u.email,
                        c.phone,
                        c.street,
                        c.number,
                        c.complement,
                        c.neighborhood,
                        c.city,
                        c.state,
                        c.zip_code,
                        (select uc.accepted from user_consents uc where uc.user_id = :id and uc.type = 'LGPD' limit 1) as accept_lgpd,
                        (select uc.accepted from user_consents uc where uc.user_id = :id and uc.type = 'MARKETING' limit 1) as accept_marketing
                    from clients c
                        inner join users u on c.id = u.id
                    where c.id = :id
            """, nativeQuery = true)
    Optional<ClientView> findByIdView(@Param("id") Long id);

    @Query(value = """
            select
                u.id,
                u.name,
                u.cpf,
                u.email,
                c.phone,
                c.street,
                c.number,
                c.complement,
                c.neighborhood,
                c.city,
                c.state,
                c.zip_code,
                (select uc.accepted from user_consents uc where uc.user_id = c.id and uc.type = 'LGPD' limit 1) as accept_lgpd,
                (select uc.accepted from user_consents uc where uc.user_id = c.id and uc.type = 'MARKETING' limit 1) as accept_marketing
            from clients c
                inner join users u on c.id = u.id
    """, nativeQuery = true)
    Page<ClientView> findAllView(Pageable pageable);
}
