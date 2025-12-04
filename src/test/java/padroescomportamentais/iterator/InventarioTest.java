package padroescomportamentais.iterator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InventarioTest {

    @Test
    void deveContarProdutosDisponiveis() {
        Estoque estoque = new Estoque(
                new Produto("Teclado", true),
                new Produto("Mouse", true),
                new Produto("Monitor", false),
                new Produto("Webcam", true)
        );
        assertEquals(3, Inventario.contarProdutosDisponiveis(estoque));
    }

    @Test
    void deveContarTotalProdutos() {
        Estoque estoque = new Estoque(
                new Produto("Teclado", true),
                new Produto("Mouse", true),
                new Produto("Monitor", false),
                new Produto("Webcam", true)
        );
        assertEquals(4, Inventario.contarTotalProdutos(estoque));
    }

}
