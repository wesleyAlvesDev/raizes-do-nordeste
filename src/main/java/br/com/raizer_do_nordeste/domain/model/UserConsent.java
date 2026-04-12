package br.com.raizer_do_nordeste.domain.model;

import br.com.raizer_do_nordeste.domain.enums.ConsentType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserConsent {
    private Long id;
    private long userId;
    private ConsentType type;
    private boolean accepted;
    private String version;
    private LocalDateTime acceptedAt;
    private LocalDateTime revokedAt;
}
