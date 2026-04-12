package br.com.raizer_do_nordeste.infrastructure.persistence.entity;

import br.com.raizer_do_nordeste.domain.enums.LoyaltyTransactionType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "loyalty_transactions",
        indexes = {
                @Index(name = "idx_loyalty_client", columnList = "client_id")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoyaltyTransactionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private ClientEntity client;

    private Integer points;

    @Enumerated(EnumType.STRING)
    private LoyaltyTransactionType type;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
