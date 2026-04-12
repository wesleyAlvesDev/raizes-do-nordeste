package br.com.raizer_do_nordeste.application.dto.associated;

import br.com.raizer_do_nordeste.domain.model.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssociatedOutput {
    private long id;
    private String name;
    private String email;
    private String cpf;
    private Set<Role> roles;
    private int unitId;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
