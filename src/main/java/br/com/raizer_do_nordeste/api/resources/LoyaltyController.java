package br.com.raizer_do_nordeste.api.resources;

import br.com.raizer_do_nordeste.api.port.LoyaltyAPI;
import br.com.raizer_do_nordeste.application.usecase.LoyaltyUseCase;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.LoyaltyTransactionEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class LoyaltyController implements LoyaltyAPI {

    private final LoyaltyUseCase loyaltyUseCase;

    @Override
    public ResponseEntity<Integer> saldo(Long clientId) {
        return ResponseEntity.ok(loyaltyUseCase.getSaldo(clientId));
    }

    @Override
    public ResponseEntity<List<LoyaltyTransactionEntity>> historico(Long clientId) {
        return ResponseEntity.ok(loyaltyUseCase.getHistorico(clientId));
    }

    @Override
    public  ResponseEntity<Void> earn(Long clientId, Integer points){
        loyaltyUseCase.earnPoints(clientId, points);
        return ResponseEntity.ok().build();
    }

    @Override
    public ResponseEntity<Void> redeem(Long clientId, Integer points) {
        loyaltyUseCase.redeemPoints(clientId, points);
        return ResponseEntity.ok().build();
    }
}