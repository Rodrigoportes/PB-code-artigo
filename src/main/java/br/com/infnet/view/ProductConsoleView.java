package br.com.infnet.view;
import br.com.infnet.controller.ProductController;
import br.com.infnet.exception.ProductValidationException;
import br.com.infnet.model.Product;
import br.com.infnet.repository.ProductRepository;


public class ProductConsoleView {

    // A View interage apenas com o Controller
    private final ProductController controller;
    private final ProductRepository repository; // Mantido aqui para o DELETE simplificado

    public ProductConsoleView(ProductController controller, ProductRepository repository) {
        this.controller = controller;
        this.repository = repository;
    }

    public void runSimulation() {
        System.out.println("--- Execução da Simulação CRUD (Versão Refatorada) ---");

        // CREATE1
        System.out.println("\n[A] Tentativa de Criação de Produto Válido:");
        Long productId = null;

        try {
            // A View passa a entrada para o Controller
            Product createdProduct = controller.createProduct("Smart TV 55", 2500.0, 5);
            productId = createdProduct.getId();
            System.out.println("SUCESSO: Produto Criado: ID=" + productId + ", Nome=" + createdProduct.getName());
        } catch (ProductValidationException e) {
            System.err.println("ERRO de Validação na Criação: " + e.getMessage());
        }

        // CREATE2
        System.out.println("\n[B] Tentativa de Criação de Produto Inválido (Preço Negativo):");
        try {
            controller.createProduct("Produto Zero", -10.0, 1);
        } catch (ProductValidationException e) {
            System.err.println("SUCESSO: Exceção de Validação Capturada: " + e.getMessage());
        }

        // READ
        System.out.println("\n[C] Leitura do Produto ID 1:");
        if (productId != null) {
            controller.getProductById(productId).ifPresentOrElse(
                    foundProduct -> System.out.println("SUCESSO: Produto Encontrado: " + foundProduct.getName() + ", Preço: " + foundProduct.getPrice()),
                    () -> System.err.println("ERRO: Produto não encontrado.")
            );
        }

        // UPDATE
        System.out.println("\n[D] Atualização Válida (Apenas Preço):");
        if (productId != null) {
            try {
                // A View passa a entrada para o Controller
                Product updatedProduct = controller.updateProductDetails(productId, null, 2399.99, null);
                System.out.println("SUCESSO: Produto Atualizado. Novo Preço: " + updatedProduct.getPrice());
            } catch (Exception e) {
                System.err.println("ERRO: " + e.getMessage());
            }
        }

        // UPDATE
        System.out.println("\n[E] Atualização Inválida (Nome Vazio):");
        if (productId != null) {
            try {
                controller.updateProductDetails(productId, "", null, null);
            } catch (ProductValidationException e) {
                System.err.println("SUCESSO: Exceção de Validação Capturada: " + e.getMessage());
            }
        }

        // DELETE
        System.out.println("\n[F] Exclusão do Produto ID " + productId + ":");
        if (productId != null) {
            try {
                repository.delete(productId);
                System.out.println("SUCESSO: A exclusão foi processada.");
            } catch (Exception e) {
                System.err.println("ERRO na exclusão: " + e.getMessage());
            }
        }

        System.out.println("\n--- Fim da Simulação (Refatorada) ---");
    }
}