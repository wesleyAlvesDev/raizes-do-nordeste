package br.com.raizer_do_nordeste.domain.service;

import br.com.raizer_do_nordeste.application.dto.payment.PaymentMethodRequest;
import br.com.raizer_do_nordeste.application.usecase.PaymentUseCase;
import br.com.raizer_do_nordeste.domain.enums.RequestChannel;
import br.com.raizer_do_nordeste.domain.enums.OrderStatus;
import br.com.raizer_do_nordeste.domain.enums.PaymentMethod;
import br.com.raizer_do_nordeste.domain.repository.OrderRepository;
import br.com.raizer_do_nordeste.domain.repository.PaymentRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.OrderEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.PaymentEntity;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PaymentService implements PaymentUseCase {

    private final OrderRepository orderRepository;
    private final LoyaltyService loyaltyService;
    private final PaymentRepository paymentRepository;

    @Override
    @Transactional
    public String process(Long orderId, PaymentMethodRequest paymentMethodRequest) {
        OrderEntity order = orderRepository.findById(orderId);

        PaymentMethod method = PaymentMethod.valueOf(paymentMethodRequest.method());

        validateOrderForPayment(order);
        validatePaymentMethod(method);
        validateMethodByChannel(method, order.getRequestChannel());

        Optional<PaymentEntity> existing = paymentRepository.findByOrderId(orderId);
        if (existing.isPresent()) {
            return "Pagamento já iniciado para pedido " + orderId;
        }

        PaymentEntity payment = PaymentEntity.builder()
                .order(order)
                .method(method)
                .amount(order.getTotal())
                .status("PROCESSING")
                .createdAt(LocalDateTime.now())
                .build();

        paymentRepository.save(payment);

        return "Pagamento iniciado para pedido " + orderId + " via " + method;
    }

    @Override
    @Transactional
    public String confirm(Long orderId) {
        OrderEntity order = orderRepository.findById(orderId);

        validateOrderForConfirmation(order);

        PaymentEntity payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Pagamento não encontrado"));

        if ("CONFIRMED".equals(payment.getStatus())) {
            return "Pagamento já confirmado";
        }

        payment.setStatus("CONFIRMED");
        paymentRepository.save(payment);

        orderRepository.updateStatus(orderId, OrderStatus.PAID);

        if (order.getClient() != null) {
            Long clientId = order.getClient().getId();
            int points = order.getTotal().setScale(0, RoundingMode.DOWN).intValue();
            loyaltyService.earnPoints(clientId, points);
        }

        return "Pagamento confirmado para pedido " + orderId;
    }

    private void validateOrderForPayment(OrderEntity order) {
        if (order == null) {
            throw new RuntimeException("Pedido não encontrado");
        }

        if (order.getStatus() != OrderStatus.CREATED) {
            throw new RuntimeException("Pedido não está em estado válido para pagamento");
        }

        if (order.getTotal() == null || order.getTotal().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Valor do pedido inválido");
        }
    }

    private void validateOrderForConfirmation(OrderEntity order) {
        if (order.getStatus() == OrderStatus.PAID) {
            return;
        }

        if (order.getStatus() != OrderStatus.CREATED) {
            throw new RuntimeException("Pedido não pode ser confirmado");
        }
    }

    private void validatePaymentMethod(PaymentMethod method) {
        if (method == null) {
            throw new RuntimeException("Forma de pagamento é obrigatória");
        }
    }

    private void validateMethodByChannel(PaymentMethod method, RequestChannel canal) {
        if (method == PaymentMethod.DINHEIRO && canal == RequestChannel.APP) {
            throw new RuntimeException("Dinheiro não permitido para APP");
        }

        if (canal == RequestChannel.APP && method == PaymentMethod.DEBITO) {
            throw new RuntimeException("Débito não permitido para APP");
        }

        if (canal == RequestChannel.WEB && method == PaymentMethod.DINHEIRO) {
            throw new RuntimeException("Dinheiro não permitido para WEB");
        }
    }
}
