package br.com.raizer_do_nordeste.application.usecase;

import br.com.raizer_do_nordeste.infrastructure.persistence.entity.LoyaltyTransactionEntity;

import java.util.List;

public interface LoyaltyUseCase {
    void redeemPoints(Long clientId, Integer points);

    void earnPoints(Long clientId, Integer points);

    List<LoyaltyTransactionEntity> getHistorico(Long clientId);

    Integer getSaldo(Long clientId);
}
