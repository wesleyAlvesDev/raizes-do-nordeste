package br.com.raizer_do_nordeste.application.dto.product;

import java.time.LocalDateTime;

public record ProductOutput(
        Long id,
        String name,
        String description,
        long code,
        String category,
        String distributor,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
