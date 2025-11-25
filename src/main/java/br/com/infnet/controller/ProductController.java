package br.com.infnet.controller;

import br.com.infnet.exception.ProductValidationException;
import br.com.infnet.model.Product;
import br.com.infnet.service.ProductServiceRefactored;
import java.util.Optional;

/**
 * Controller Refatorado: Intermediário entre a View e o Serviço de Negócio.
 * Esta classe é limpa e foca apenas na coordenação.
 */
public class ProductController {

    private final ProductServiceRefactored productService;

    public ProductController(ProductServiceRefactored productService) {
        this.productService = productService;
    }

    // CREATE
    public Product createProduct(String name, double price, int quantity) throws ProductValidationException {
        Product newProduct = new Product(null, name, price, quantity);
        return productService.createProduct(newProduct);
    }

    // READ
    public Optional<Product> getProductById(Long id) {
        try {
            return Optional.of(productService.findProduct(id));
        } catch (RuntimeException e) {
            return Optional.empty();
        }
    }

    // UPDATE
    public Product updateProductDetails(Long id, String name, Double price, Integer quantity) throws ProductValidationException {
        return productService.updateProduct(id, name, price, quantity);
    }

    // DELETE - (O Controller deve orquestrar a remoção, mas a lógica de remoção está no repositório)
    // Para simplificar, vamos manter a exclusão via serviço/repositório.
}
