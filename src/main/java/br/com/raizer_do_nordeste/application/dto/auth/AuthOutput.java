package br.com.raizer_do_nordeste.application.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;

public record AuthOutput(
        @Schema(example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
        String access_token,
        @Schema(example = "3600")
        Long expire_in,
        @Schema(example = "Bearer")
        String token_type) {
}
