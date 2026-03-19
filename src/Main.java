import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Teclado", 120.00));
        produtos.add(new Produto("Mouse", 80.50));
        produtos.add(new Produto("Monitor", 950.90));
        produtos.add(new Produto("Headset", 199.99));

        ListaUtil.ordenarExibir(produtos);
    }
}