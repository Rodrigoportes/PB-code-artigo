package br.com.infnet.service;
import br.com.infnet.exception.ProductValidationException;
import br.com.infnet.model.Product;
import br.com.infnet.repository.ProductRepository;
import java.util.Optional;


public class ProductServiceLegacy {

    private final ProductRepository repository;

    public ProductServiceLegacy(ProductRepository repository) {
        this.repository = repository;
    }

    public Product createProduct(Product product) {
        // Validação misturada com lógica de criação
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new ProductValidationException("O nome do produto é obrigatório.");
        }
        if (product.getPrice() <= 0) {
            throw new ProductValidationException("O preço deve ser maior que zero.");
        }
        return repository.save(product);
    }

    // Método com alta Complexidade Ciclomática (CC).
    // O artigo menciona CC=9 devido a muitos 'if/else' aninhados ou sequenciais.
    public Product updateProduct(Long id, String newName, Double newPrice, Integer newQuantity) {

        Optional<Product> optionalProduct = repository.findById(id);

        // Condicional de existência (CC +1)
        if (!optionalProduct.isPresent()) {
            throw new RuntimeException("Produto não encontrado.");
        }

        Product product = optionalProduct.get();

        // Validação do nome (CC +2, pois há 2 checagens)
        if (newName != null && !newName.trim().isEmpty()) {
            product.setName(newName);
        } else if (newName != null) { // Caso em que é passado nulo ou vazio
            throw new ProductValidationException("O nome não pode ser vazio.");
        }

        // Validação do preço (CC +3, pois há 3 checagens)
        if (newPrice != null) {
            if (newPrice > 0) {
                product.setPrice(newPrice);
            } else {
                throw new ProductValidationException("O preço deve ser positivo.");
            }
        }

        // Validação da quantidade (CC +3, pois há 3 checagens)
        if (newQuantity != null) {
            if (newQuantity >= 0) {
                product.setQuantity(newQuantity);
            } else {
                throw new ProductValidationException("A quantidade não pode ser negativa.");
            }
        }


        return repository.save(product);
    }

    public Product findProduct(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado."));
    }
}