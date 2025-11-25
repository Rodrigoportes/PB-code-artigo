package br.com.infnet;

import br.com.infnet.controller.ProductController;
import br.com.infnet.repository.ProductRepository;
import br.com.infnet.repository.InMemoryProductRepository; // <-- ESTE IMPORT ESTAVA FALTANDO
import br.com.infnet.service.ProductServiceRefactored;
import br.com.infnet.service.ProductValidator;
import br.com.infnet.view.ProductConsoleView;

/**
 * Ponto de entrada da aplicação (Main) Refatorada.
 * Responsável por inicializar (bootstrapping) os componentes e as dependências.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("--- Inicializando Aplicação de Produtos (Refatorada) ---");

        ProductRepository repository = new InMemoryProductRepository();
        ProductValidator validator = new ProductValidator();

        ProductServiceRefactored productService = new ProductServiceRefactored(repository, validator);

        ProductController controller = new ProductController(productService);

        ProductConsoleView view = new ProductConsoleView(controller, repository);
        view.runSimulation();
    }
}

