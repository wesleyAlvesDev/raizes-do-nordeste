package br.com.raizer_do_nordeste.application.usecase;

import br.com.raizer_do_nordeste.application.dto.payment.PaymentMethodRequest;

public interface PaymentUseCase {
    String process(Long orderId, PaymentMethodRequest method);

    String confirm(Long orderId);
}
