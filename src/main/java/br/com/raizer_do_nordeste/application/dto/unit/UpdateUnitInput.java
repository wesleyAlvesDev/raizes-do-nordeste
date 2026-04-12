package br.com.raizer_do_nordeste.application.dto.unit;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateUnitInput(@Schema(example = "Unidade Centro 2") @NotNull String name,
                              @Schema(example = "103") @NotNull int code,
                              @Schema(example = "Rua das Flores") @NotNull String address,
                              @Schema(example = "123") @NotNull int number,
                              @Schema(example = "São Paulo") @NotNull String city,
                              @Schema(example = "SP") @NotNull @Size(min = 2, max = 2) String state,
                              @Schema(example = "Sala 45") @NotNull String complement,
                              @Schema(example = "+5511999999999") @NotNull String phone,
                              @Schema(example = "true") @NotNull boolean active) {
}
