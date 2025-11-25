package br.com.infnet.repository;
import br.com.infnet.model.Product;
import java.util.Optional;


// Usada para injetar a dependência e permitir o uso de Mocks nos testes.
public interface ProductRepository {
    Optional<Product> findById(Long id);
    Product save(Product product);
    void delete(Long id);
    // Adicione outros métodos CRUD
}
