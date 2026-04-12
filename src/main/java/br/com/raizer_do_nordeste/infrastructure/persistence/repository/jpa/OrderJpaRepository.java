package br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa;

import br.com.raizer_do_nordeste.domain.enums.RequestChannel;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderJpaRepository extends JpaRepository<OrderEntity, Long> {
    List<OrderEntity> findByRequestChannel(RequestChannel requestChannel);
}