package br.com.raizer_do_nordeste.domain.exception;

public class OrderNotAllowedException extends RuntimeException {
    public OrderNotAllowedException() {
    }
    public OrderNotAllowedException(String message) {
        super(message);
    }
}
