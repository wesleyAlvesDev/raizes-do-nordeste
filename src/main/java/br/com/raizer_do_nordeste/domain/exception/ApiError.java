package br.com.raizer_do_nordeste.domain.exception;

import java.time.Instant;

public record ApiError(

        String message,
        int status,
        String path,
        Instant timestamp

) {}
