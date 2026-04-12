package br.com.raizer_do_nordeste.api.resources;

import br.com.raizer_do_nordeste.api.port.OrderAPI;
import br.com.raizer_do_nordeste.application.dto.order.CreateOrderRequest;
import br.com.raizer_do_nordeste.application.dto.order.OrderResponse;
import br.com.raizer_do_nordeste.application.usecase.OrderUseCase;
import br.com.raizer_do_nordeste.domain.enums.RequestChannel;
import br.com.raizer_do_nordeste.domain.enums.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class OrderController implements OrderAPI {

    private final OrderUseCase useCase;

    @Override
    public ResponseEntity<OrderResponse> create(CreateOrderRequest request) {
        return ResponseEntity.ok(useCase.create(request));
    }

    @Override
    public ResponseEntity<List<OrderResponse>> findAll(RequestChannel requestChannel) {
        return ResponseEntity.ok(useCase.findAll(requestChannel));
    }

    @Override
    public ResponseEntity<OrderResponse> findById(Long id) {
        return ResponseEntity.ok(useCase.findById(id));
    }

    @Override
    public ResponseEntity<Void> updateStatus(Long id, OrderStatus status) {
        useCase.updateStatus(id, status);
        return ResponseEntity.noContent().build();
    }
}
