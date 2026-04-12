package br.com.raizer_do_nordeste.application.dto.order;

import br.com.raizer_do_nordeste.domain.enums.RequestChannel;
import br.com.raizer_do_nordeste.domain.enums.OrderStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
@Data
public class OrderResponse {
    private Long id;
    private RequestChannel requestChannel;
    private OrderStatus status;
    private BigDecimal total;
    private Long clientId;
    private Long unitId;
    private LocalDateTime createdAt;
}
