package br.com.infnet.exception;

// Exceção personalizada para erros de regra de negócio/validação.
public class ProductValidationException extends RuntimeException {
    public ProductValidationException(String message) {
        super(message);
    }
}
