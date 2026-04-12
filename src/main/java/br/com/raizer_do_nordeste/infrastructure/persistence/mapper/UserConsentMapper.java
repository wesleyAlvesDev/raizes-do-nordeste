package br.com.raizer_do_nordeste.infrastructure.persistence.mapper;

import br.com.raizer_do_nordeste.domain.model.UserConsent;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.UserConsentEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserConsentMapper {
    UserConsent toDomain(UserConsentEntity entity);
    UserConsentEntity toEntity(UserConsent unit);
}
