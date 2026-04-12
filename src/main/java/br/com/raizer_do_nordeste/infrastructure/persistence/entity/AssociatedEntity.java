package br.com.raizer_do_nordeste.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "associated")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssociatedEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "unit_id")
    private UnitEntity unit;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private UserEntity user;
}
