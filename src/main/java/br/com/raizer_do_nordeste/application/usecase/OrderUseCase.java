package br.com.raizer_do_nordeste.application.usecase;

import br.com.raizer_do_nordeste.application.dto.order.CreateOrderRequest;
import br.com.raizer_do_nordeste.application.dto.order.OrderResponse;
import br.com.raizer_do_nordeste.domain.enums.RequestChannel;
import br.com.raizer_do_nordeste.domain.enums.OrderStatus;

import java.util.List;

public interface OrderUseCase {
    OrderResponse create(CreateOrderRequest request);
    List<OrderResponse> findAll(RequestChannel requestChannel);
    OrderResponse findById(Long id);
    void updateStatus(Long id, OrderStatus status);
}
