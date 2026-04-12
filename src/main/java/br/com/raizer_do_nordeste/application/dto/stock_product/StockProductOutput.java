package br.com.raizer_do_nordeste.application.dto.stock_product;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record StockProductOutput(
        Long id,
        Long productId,
        Long unitId,
        BigDecimal price,
        Integer stock,
        boolean available,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
