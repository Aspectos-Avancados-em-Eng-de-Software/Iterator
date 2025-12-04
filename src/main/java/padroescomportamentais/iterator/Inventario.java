package padroescomportamentais.iterator;

import java.util.Iterator;

public class Inventario {

    public static Integer contarProdutosDisponiveis(Estoque estoque) {
        int quantidade = 0;
        for (Produto produto : estoque) {
            if (produto.isDisponivel()) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public static Integer contarTotalProdutos(Estoque estoque) {
        int quantidade = 0;
        for (Iterator a = estoque.iterator(); a.hasNext(); ) {
            quantidade++;
            a.next();
        }
        return quantidade;
    }

}