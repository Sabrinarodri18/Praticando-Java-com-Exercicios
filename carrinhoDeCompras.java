import java.util.ArrayList;
import java.util.List;

public class carrinhoDeCompras {
    String nome;
    double preco;
    int quantidade;

    double valorTotal() {
        return preco * quantidade;
    }

    public static void main(String[] args) {
        carrinhoDeCompras produto1 = new carrinhoDeCompras();
        produto1.nome = "Camiseta";
        produto1.preco = 25.99;
        produto1.quantidade = 1;

        carrinhoDeCompras produto2 = new carrinhoDeCompras();
        produto2.nome = "Oculos de sol";
        produto2.preco = 50.00;
        produto2.quantidade = 2;

        carrinhoDeCompras produto3 = new carrinhoDeCompras();
        produto3.nome = "Mouse";
        produto3.preco = 35.00;
        produto3.quantidade = 1;

        List<carrinhoDeCompras> carrinho = new ArrayList<>();
        carrinho.add(produto1);
        carrinho.add(produto2);
        carrinho.add(produto3);

        double totalCompra = 0;
        for (carrinhoDeCompras produto : carrinho) {
            totalCompra += produto.valorTotal();
        }
         System.out.printf("Total da compra: R$ %.2f\n", totalCompra);
    }
}




/* esse programa encapsula as informações de um produto no carrinho e define um método específico para calcular o total daquele item, com base no preço unitário e na quantidade. */