package br.com.infnet.repository;
import br.com.infnet.model.Product;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;


// Esta classe representa o arquivo que está faltando ou com erro de nomeação na sua visualização.
public class InMemoryProductRepository implements ProductRepository {

    // Simula a tabela do banco de dados
    private final Map<Long, Product> storage = new HashMap<>();
    private long nextId = 1L;

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            // Se for um novo produto (CREATE)
            product = new Product(nextId, product.getName(), product.getPrice(), product.getQuantity());
            nextId++;
        }
        // SAVE (tanto para CREATE quanto para UPDATE)
        storage.put(product.getId(), product);
        return product;
    }

    @Override
    public void delete(Long id) {
        storage.remove(id);
        System.out.println("Produto " + id + " removido.");
    }
}
