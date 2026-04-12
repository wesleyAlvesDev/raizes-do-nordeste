package br.com.raizer_do_nordeste.domain.service;

import br.com.raizer_do_nordeste.application.usecase.LoyaltyUseCase;
import br.com.raizer_do_nordeste.domain.repository.LoyaltyRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.LoyaltyTransactionEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
@RequiredArgsConstructor
public class LoyaltyService implements LoyaltyUseCase {

    private final LoyaltyRepository loyaltyRepository;

    @Override
    public void redeemPoints(Long clientId, Integer points) {
        loyaltyRepository.redeemPoints(clientId, points);
    }

    @Override
    public void earnPoints(Long clientId, Integer points) {
        loyaltyRepository.earnPoints(clientId, points);
    }

    @Override
    public List<LoyaltyTransactionEntity> getHistorico(Long clientId) {
        return loyaltyRepository.getHistorico(clientId);
    }

    @Override
    public Integer getSaldo(Long clientId) {
        return loyaltyRepository.getSaldo(clientId);
    }
}
