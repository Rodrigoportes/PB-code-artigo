package br.com.infnet;
import br.com.infnet.repository.InMemoryProductRepository;
import br.com.infnet.view.ProductConsoleViewLegacy;
import br.com.infnet.repository.ProductRepository;
import br.com.infnet.service.ProductServiceLegacy;
import br.com.infnet.controller.ProductControllerLegacy;

public class MainApplicationLegacy {

    public static void main(String[] args) {
        System.out.println("--- Inicializando Aplicação de Produtos (LEGADO) ---");

        // Inicialização da Camada de Persistência
        ProductRepository repository = new InMemoryProductRepository();

        // Inicialização da Camada de Serviço Legado
        ProductServiceLegacy legacyService = new ProductServiceLegacy(repository);

        // Inicialização da Camada de Controller
        ProductControllerLegacy controller = new ProductControllerLegacy(legacyService);

        // Inicialização e Execução da Camada de Apresentação  Legado
        ProductConsoleViewLegacy view = new ProductConsoleViewLegacy(controller, repository);
        view.runSimulation();
    }
}