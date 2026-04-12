package br.com.raizer_do_nordeste.domain.exception;

public class NotFoundException extends RuntimeException {

    public NotFoundException() {
        super("Não encontrado");
    }

    public NotFoundException(String message) {
        super(message);
    }

}
