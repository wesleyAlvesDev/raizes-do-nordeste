package br.com.raizer_do_nordeste.application.dto.order;

import br.com.raizer_do_nordeste.domain.enums.RequestChannel;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class CreateOrderRequest {
    @NotNull
    @Schema(example = "APP")
    private RequestChannel requestChannel;

    @NotNull
    @Schema(example = "1")
    private Long unitId;

    @Schema(example = "2")
    private Long clientId;

    @NotEmpty
    private List<OrderItemRequest> items;
}
