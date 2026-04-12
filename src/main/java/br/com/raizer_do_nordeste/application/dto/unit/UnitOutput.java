package br.com.raizer_do_nordeste.application.dto.unit;

import java.time.LocalDateTime;

public record UnitOutput(
        long id,
        String name,
        int code,
        String address,
        int number,
        String city,
        String state,
        String complement,
        String phone,
        boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
