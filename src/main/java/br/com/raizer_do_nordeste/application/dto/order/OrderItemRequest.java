package br.com.raizer_do_nordeste.application.dto.order;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderItemRequest {

    @NotNull
    @Schema(example = "1")
    private Long productId;

    @NotNull
    @Schema(example = "10")
    private Integer quantity;
}
