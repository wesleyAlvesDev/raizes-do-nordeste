package br.com.raizer_do_nordeste.domain.repository;

import br.com.raizer_do_nordeste.domain.enums.ConsentType;
import br.com.raizer_do_nordeste.domain.model.UserConsent;

import java.util.Optional;

public interface UserConsentRepository {
    void save(UserConsent consent);

    Optional<UserConsent> findActiveConsent(Long userId, ConsentType type);
}
