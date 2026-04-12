package br.com.raizer_do_nordeste.application.dto.client;

public record ClientOutput(
        String id,

        String name,

        String cpf,

        String email,

        String phone,

        String street,

        String number,

        String complement,

        String neighborhood,

        String city,

        String state,

        String zip_code,

        Boolean accept_lgpd,

        Boolean accept_marketing
) {
}
