package br.com.raizer_do_nordeste.application.dto.associated;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record RegisterAssociatedInput(
        @Schema(example = "João da Silca", description = "Nome Completo") @NotNull String name,
        @Schema(example = "joao@email.com", description = "Email") @NotNull String email,
        @Schema(example = "12345678", description = "Senha") @NotNull String password,
        @Schema(example = "72319680071", description = "CPF") @NotNull String cpf,
        @Schema(example = "ATENDENTE", description = "Papel do Usuário") @NotNull String role,
        @Schema(example = "103", description = "Código da Unidade") @NotNull int unitCode,
        @Schema(example = "true", description = "Status do Usuário") @NotNull boolean active
) {
}
