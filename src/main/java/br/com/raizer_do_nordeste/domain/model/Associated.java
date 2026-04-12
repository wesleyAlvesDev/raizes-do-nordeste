package br.com.raizer_do_nordeste.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Associated {
    private Long id;
    private long unitId;
    private long userId;
}
