package br.com.infnet.service;
import br.com.infnet.exception.ProductValidationException;
import br.com.infnet.model.Product;


public class ProductValidator {

    public void validateForCreation(Product product) {
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new ProductValidationException("O nome do produto é obrigatório.");
        }
        if (product.getPrice() <= 0) {
            throw new ProductValidationException("O preço deve ser maior que zero.");
        }
        // Adicionar outras validações, como estoque inicial positivo, se necessário.
        if (product.getQuantity() < 0) {
            throw new ProductValidationException("A quantidade inicial não pode ser negativa.");
        }
    }

    public void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new ProductValidationException("O nome do produto não pode ser vazio.");
        }
    }

    public void validatePrice(Double price) {
        if (price == null || price <= 0) {
            throw new ProductValidationException("O preço do produto deve ser positivo.");
        }
    }
}
