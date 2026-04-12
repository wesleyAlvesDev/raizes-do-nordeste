package br.com.raizer_do_nordeste.domain.service;

import br.com.raizer_do_nordeste.domain.enums.ConsentType;
import br.com.raizer_do_nordeste.domain.model.User;
import br.com.raizer_do_nordeste.domain.model.UserConsent;
import br.com.raizer_do_nordeste.domain.repository.UserConsentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserConsentService {

    private final UserConsentRepository repository;

    public void giveConsent(User user, ConsentType type, String version) {

        UserConsent consent = new UserConsent();
        consent.setUserId(user.getId());
        consent.setType(type);
        consent.setAccepted(true);
        consent.setVersion(version);
        consent.setAcceptedAt(LocalDateTime.now());

        repository.save(consent);
    }

    public void revokeConsent(Long userId, ConsentType type) {

        repository.findActiveConsent(userId, type)
                .ifPresent(consent -> {
                    consent.setAccepted(false);
                    consent.setRevokedAt(LocalDateTime.now());
                    repository.save(consent);
                });
    }

    public boolean hasActiveConsent(Long userId, ConsentType type) {

        return repository.findActiveConsent(userId, type)
                .isPresent();
    }
}
