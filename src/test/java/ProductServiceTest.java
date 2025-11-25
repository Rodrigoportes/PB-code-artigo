import br.com.infnet.exception.ProductValidationException;
import br.com.infnet.model.Product;
import br.com.infnet.repository.ProductRepository;
import br.com.infnet.service.ProductValidator;
import br.com.infnet.service.ProductServiceRefactored;
import br.com.infnet.service.ProductServiceLegacy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


// SIMULAÇÃO DE TESTES: Demonstra como os testes garantem o comportamento
// e como a refatoração facilita a escrita de testes.
public class ProductServiceTest {

    // Mock para simular o banco de dados (Repository)
    private ProductRepository mockRepository;

    // Serviços a serem testados
    private ProductServiceLegacy legacyService;
    private ProductServiceRefactored refactoredService;

    // Componente de validação real
    private ProductValidator validator;

    // Produto de teste
    private final Long PRODUCT_ID = 1L;
    private Product existingProduct;

    @BeforeEach
    void setUp() {
        // Inicializa o mock e os objetos
        mockRepository = mock(ProductRepository.class);
        validator = new ProductValidator();
        legacyService = new ProductServiceLegacy(mockRepository);
        refactoredService = new ProductServiceRefactored(mockRepository, validator);

        // Define o produto existente
        existingProduct = new Product(PRODUCT_ID, "Tinta Acrílica", 50.0, 10);

        // Configura o comportamento padrão do mock: encontrar produto por ID
        when(mockRepository.findById(PRODUCT_ID)).thenReturn(Optional.of(existingProduct));
        // Configura o comportamento padrão do mock: salvar
        when(mockRepository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));
    }

    // --- Testes para o Serviço Legado (Complexos devido ao Acoplamento) ---

    @Test
    void legacy_updateProduct_shouldFailWhenPriceIsNegative() {
        // CENÁRIO: O teste precisa forçar um caminho de erro no LegacyService
        // O teste valida a complexidade do método Legacy, conforme o artigo.

        // ACT & ASSERT: Espera-se uma ProductValidationException
        assertThrows(ProductValidationException.class, () -> {
            legacyService.updateProduct(PRODUCT_ID, null, -10.0, null);
        }, "Legacy Service falhou em validar preço negativo.");

        // VERIFICAR: Garante que o método save NUNCA foi chamado.
        verify(mockRepository, never()).save(any(Product.class));
    }

    // --- Testes para o Serviço Refatorado (Simples e Focados) ---

    @Test
    void refactored_updateProduct_shouldUpdateOnlyName() {
        // CENÁRIO: Teste simples, focado apenas na atualização de um campo.
        String newName = "Tinta Látex Premium";

        // ACT
        Product updatedProduct = refactoredService.updateProduct(PRODUCT_ID, newName, null, null);

        // ASSERT: Verifica se o nome foi alterado e os outros campos permaneceram
        assertEquals(newName, updatedProduct.getName());
        assertEquals(50.0, updatedProduct.getPrice());

        // VERIFICAR: O mock deve ter sido chamado para salvar o produto atualizado
        verify(mockRepository, times(1)).save(updatedProduct);
    }

    @Test
    void refactored_updateProduct_shouldFailWhenNameIsInvalid() {
        // CENÁRIO: O teste delega a validação ao ProductValidator, mostrando o desacoplamento.
        String invalidName = "";

        // ACT & ASSERT: Espera-se que a exceção de validação seja lançada.
        assertThrows(ProductValidationException.class, () -> {
            refactoredService.updateProduct(PRODUCT_ID, invalidName, null, null);
        }, "Refactored Service falhou em usar o Validador para nome inválido.");

        // VERIFICAR: Garante que o método save NUNCA foi chamado.
        verify(mockRepository, never()).save(any(Product.class));
    }

    // --- Testes para o Componente de Validação Isolado ---

    @Test
    void validator_validateForCreation_shouldThrowExceptionForZeroPrice() {
        // CENÁRIO: Teste unitário puro focado apenas na lógica de validação.
        Product zeroPriceProduct = new Product(2L, "Teste", 0.0, 5);

        // ACT & ASSERT: A Complexidade Ciclomática (CC=1) é baixa e o teste é direto.
        assertThrows(ProductValidationException.class, () -> {
            validator.validateForCreation(zeroPriceProduct);
        }, "Validator falhou em identificar preço zero.");
    }
}
