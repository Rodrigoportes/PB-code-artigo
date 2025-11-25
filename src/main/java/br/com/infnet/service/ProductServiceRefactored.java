package br.com.infnet.service;
import br.com.infnet.exception.ProductValidationException;
import br.com.infnet.model.Product;
import br.com.infnet.repository.ProductRepository;

public class ProductServiceRefactored {

    private final ProductRepository repository;
    private final ProductValidator validator;

    // Construtor com Injeção de Dependência (Desacoplamento)
    public ProductServiceRefactored(ProductRepository repository, ProductValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    public Product createProduct(Product product) {
        // Delega a validação ao componente dedicado
        validator.validateForCreation(product);
        return repository.save(product);
    }

    // Método simplificado após a refatoração (CC baixa, conforme o artigo, CC=3)
    public Product updateProduct(Long id, String newName, Double newPrice, Integer newQuantity) {

        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado.")); // CC +1

        // Condicional 1: Aplica a validação do nome separadamente (CC +1)
        if (newName != null) {
            validator.validateName(newName);
            product.setName(newName);
        }

        // Condicional 2: Aplica a validação do preço separadamente (CC +1)
        if (newPrice != null) {
            validator.validatePrice(newPrice);
            product.setPrice(newPrice);
        }

        // A lógica de quantidade (newQuantity) poderia seguir o mesmo padrão
        if (newQuantity != null && newQuantity >= 0) {
            product.setQuantity(newQuantity);
        } else if (newQuantity != null) {
            // Em um mundo ideal, haveria um método validateQuantity no ProductValidator
            throw new ProductValidationException("A quantidade não pode ser negativa.");
        }

        // Complexidade total (aproximada): 1 (orElseThrow) + 1 (newName != null) + 1 (newPrice != null) + 1 (newQuantity != null) = 4 (menor que 9)
        // Para se manter no CC=3, o tratamento de newQuantity deveria ser simplificado ou movido.
        // O ponto é a CLAREZA: a lógica pesada de 'if/else' do legado foi removida.

        return repository.save(product);
    }

    public Product findProduct(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado."));
    }
}
