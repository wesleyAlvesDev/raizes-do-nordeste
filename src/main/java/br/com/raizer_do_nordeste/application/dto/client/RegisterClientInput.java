package br.com.raizer_do_nordeste.application.dto.client;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterClientInput(
        @Schema(example = "João Silva")
        @NotNull @NotBlank String name,

        @Schema(example = "21094622052")
        @NotNull @NotBlank @Min(11) String cpf,

        @Schema(example = "joao@email.com")
        @NotNull @NotBlank String email,

        @Schema(example = "123456789")
        @NotNull @NotBlank String password,

        @Schema(example = "true")
        @NotNull boolean acceptLgpd,

        @Schema(example = "true")
        boolean acceptMarketing,

        @Schema(example = "+5599999999999")
        String phone,

        @Schema(example = "Rua das Flores")
        String street,

        @Schema(example = "123")
        Integer number,

        @Schema(example = "Apto 45")
        String complement,

        @Schema(example = "Centro")
        String neighborhood,

        @Schema(example = "São Paulo")
        String city,

        @Schema(example = "SP")
        String state,

        @Schema(example = "123456789")
        String zipCode
) {
}
