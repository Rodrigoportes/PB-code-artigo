package br.com.infnet.controller;

import br.com.infnet.exception.ProductValidationException;
import br.com.infnet.model.Product;
import br.com.infnet.service.ProductServiceLegacy;
import java.util.Optional;

/**
 * Controller Legado: Intermediário para o Serviço Legado.
 * O comportamento externo (funcionalidade) é o mesmo do refatorado.
 */
public class ProductControllerLegacy {

    private final ProductServiceLegacy legacyService;

    public ProductControllerLegacy(ProductServiceLegacy legacyService) {
        this.legacyService = legacyService;
    }

    // CREATE
    public Product createProduct(String name, double price, int quantity) throws ProductValidationException {
        Product newProduct = new Product(null, name, price, quantity);
        return legacyService.createProduct(newProduct);
    }

    // READ
    public Optional<Product> getProductById(Long id) {
        try {
            return Optional.of(legacyService.findProduct(id));
        } catch (RuntimeException e) {
            return Optional.empty();
        }
    }

    // UPDATE
    public Product updateProductDetails(Long id, String name, Double price, Integer quantity) throws ProductValidationException {
        // Esta chamada invoca o método de alta CC (9)
        return legacyService.updateProduct(id, name, price, quantity);
    }
}
