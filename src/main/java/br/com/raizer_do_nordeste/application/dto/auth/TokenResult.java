package br.com.raizer_do_nordeste.application.dto.auth;

public record TokenResult(String token, long expiresIn) {}

