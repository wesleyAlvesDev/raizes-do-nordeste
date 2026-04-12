package br.com.raizer_do_nordeste.application.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record LoginInput(
        @Schema(example = "email@email.com") @NotNull  String email,
        @Schema(example = "12345678") @NotNull String password) {
}
