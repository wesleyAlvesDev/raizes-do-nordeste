package br.com.raizer_do_nordeste.application.dto.product;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterProductInput(
        @Schema(example = "Refrigerante Cola 350ml")
        @NotNull @NotBlank String name,

        @Schema(example = "Bebida gaseificada sabor cola")
        @NotNull @NotBlank String description,

        @Schema(example = "2001")
        @NotNull long code,

        @Schema(example = "BEBIDA")
        String category,

        @Schema(example = "Fornecedor B")
        String distributor
) {
}
