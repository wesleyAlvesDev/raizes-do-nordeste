package br.com.raizer_do_nordeste.domain.repository;

import br.com.raizer_do_nordeste.infrastructure.persistence.entity.LoyaltyTransactionEntity;

import java.util.List;

public interface LoyaltyRepository {
    int getSaldo(Long clientId);
    List<LoyaltyTransactionEntity> getHistorico(Long clientId);
    void earnPoints(Long clientId, Integer points);
    void redeemPoints(Long clientId, Integer points);
}
