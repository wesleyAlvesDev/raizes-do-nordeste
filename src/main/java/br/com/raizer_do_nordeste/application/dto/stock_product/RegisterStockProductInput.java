package br.com.raizer_do_nordeste.application.dto.stock_product;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record RegisterStockProductInput(
        @Schema(example = "3") @NotNull Long productId,
        @Schema(example = "1") @NotNull Long unitId,
        @Schema(example = "8.00") @NotNull BigDecimal price,
        @Schema(example = "100") @NotNull @Min(0) Integer stock,
        @Schema(example = "true") @NotNull boolean available
) {
}
