package br.com.raizer_do_nordeste.application.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record UpdateUserInput(
        @Schema(example = "João Silva")
        @NotNull String name,

        @Schema(example = "21094622052")
        @NotNull @Min(11) String email,

        @Schema(example = "123456789")
        @NotNull String password,

        @Schema(example = "USUARIO")
        @NotNull String role,
        Boolean active,

        @Schema(example = "123")
        @NotNull long unitCode
) {
}
