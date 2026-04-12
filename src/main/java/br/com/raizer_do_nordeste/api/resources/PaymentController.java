package br.com.raizer_do_nordeste.api.resources;

import br.com.raizer_do_nordeste.api.port.PaymentAPI;
import br.com.raizer_do_nordeste.application.dto.payment.PaymentMethodRequest;
import br.com.raizer_do_nordeste.application.usecase.PaymentUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pagamentos")
@RequiredArgsConstructor
public class PaymentController implements PaymentAPI {

    private final PaymentUseCase paymentUseCase;

    @Override
    public ResponseEntity<String> pay(Long orderId, PaymentMethodRequest method) {
        return ResponseEntity.ok(paymentUseCase.process(orderId, method));
    }

    @Override
    public ResponseEntity<String> confirm(Long orderId) {
        return ResponseEntity.ok(paymentUseCase.confirm(orderId));
    }
}

