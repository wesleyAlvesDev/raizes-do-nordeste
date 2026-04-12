package br.com.raizer_do_nordeste.infrastructure.persistence.repository.impl;

import br.com.raizer_do_nordeste.domain.enums.LoyaltyTransactionType;
import br.com.raizer_do_nordeste.domain.exception.NotFoundException;
import br.com.raizer_do_nordeste.domain.repository.LoyaltyRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.ClientEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.LoyaltyAccountEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.LoyaltyTransactionEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.ClientJpaRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.LoyaltyAccountJpaRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.LoyaltyTransactionJpaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class LoyaltyRepositoryImpl implements LoyaltyRepository {

    private final ClientJpaRepository clientJpaRepository;
    private final LoyaltyAccountJpaRepository accountRepository;
    private final LoyaltyTransactionJpaRepository transactionRepository;

    @Override
    public int getSaldo(Long clientId) {
        return accountRepository.findById(clientId)
                .map(LoyaltyAccountEntity::getPoints)
                .orElse(0);
    }

    @Override
    public List<LoyaltyTransactionEntity> getHistorico(Long clientId) {
        return transactionRepository.findByClientId(clientId);
    }

    @Transactional
    @Override
    public void earnPoints(Long clientId, Integer points) {
        ClientEntity clientEntity = clientJpaRepository.findById(clientId)
                .orElseThrow(() -> new NotFoundException("Cliente não encotrado"));

        LoyaltyAccountEntity account = accountRepository.findById(clientId)
                .orElse(LoyaltyAccountEntity.builder()
                        .client(clientEntity)
                        .points(0)
                        .build());

        account.setPoints(account.getPoints() + points);
        accountRepository.save(account);

        transactionRepository.save(LoyaltyTransactionEntity.builder()
                .client(clientEntity)
                .points(points)
                .type(LoyaltyTransactionType.EARN)
                .createdAt(LocalDateTime.now())
                .build());
    }

    @Transactional
    @Override
    public void redeemPoints(Long clientId, Integer points) {
        ClientEntity clientEntity = clientJpaRepository.findById(clientId)
                .orElseThrow(() -> new NotFoundException("Cliente não encotrado"));

        LoyaltyAccountEntity account = accountRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));

        if (account.getPoints() < points) {
            throw new RuntimeException("Saldo insuficiente");
        }

        account.setPoints(account.getPoints() - points);
        accountRepository.save(account);

        transactionRepository.save(LoyaltyTransactionEntity.builder()
                .client(clientEntity)
                .points(points * -1)
                .type(LoyaltyTransactionType.REDEEM)
                .createdAt(LocalDateTime.now())
                .build());
    }
}
