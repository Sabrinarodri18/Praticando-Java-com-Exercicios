public class controleEstoque {
    String nome;
    int quantidade;

    void vender(int qtVendida) {
        if (qtVendida <= quantidade) {
            quantidade -= qtVendida;
            System.out.printf("Venda realizada.%nEstoque restante de Camiseta: %d%n", quantidade);
        } else {
            System.out.printf("Estoque insuficiente!", quantidade);
        }
    }

    public static void main(String[] args) {
        controleEstoque item = new controleEstoque();
        item.nome = "Computador";
        item.quantidade = 15;

        item.vender(13);
    }
}


/*gerenciamento para uma loja de roupas que garanta que o estoque seja atualizado corretamente a cada venda realizada.*/