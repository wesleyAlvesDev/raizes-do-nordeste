package br.com.raizer_do_nordeste.application.dto.product;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record UpdateProductInput(
        @Schema(example = "Refrigerante Cola 350ml")
        @NotNull String name,

        @Schema(example = "Bebida gaseificada sabor cola")
        String description,

        @Schema(example = "2001")
        long code,

        @Schema(example = "BEBIDA")
        String category,

        @Schema(example = "Fornecedor B")
        String distributor
) {
}
