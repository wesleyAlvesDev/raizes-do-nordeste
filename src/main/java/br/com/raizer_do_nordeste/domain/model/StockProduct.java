package br.com.raizer_do_nordeste.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StockProduct {
    private Long id;
    private Long productId;
    private Long unitId;
    private BigDecimal price;
    private Integer stock;
    private boolean available;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
