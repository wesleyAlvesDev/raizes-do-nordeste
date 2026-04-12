package br.com.raizer_do_nordeste.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private Long id;
    private String name;
    private String description;
    private long code;
    private String category;
    private String distributor;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
