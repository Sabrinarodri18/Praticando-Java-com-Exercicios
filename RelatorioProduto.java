public class RelatorioProduto {
    String name;
    double price;
    int amount;

    void exibirInformacoes() {
        System.out.printf("Produto: %s - price: %.2f - amount: %d",
                name, price, amount);
    }

    public static void main(String[] args) {
        RelatorioProduto produto1 = new RelatorioProduto();
        produto1.name = "Computador";
        produto1.price = 1000;
        produto1.amount = 1;
        produto1.exibirInformacoes();
        System.out.println(); /*pula linha*/

        RelatorioProduto produto2 = new RelatorioProduto();
        produto2.name =  "Mouse";
        produto2.price = 45.00;
        produto2.amount = 2;
        produto2.exibirInformacoes();
    }
}

/*
 * % significa que vai entrar um valor
 * 
 * %s → String (texto) ✔️
 * %d → número inteiro (int)
 * %f → número decimal (double/float)
 * 
 * %f é um formatador de número decimal (float/double) e, por padrão, ele mostra 6 casas decimais
 * então para mostrar 2 casas tipo 1750.00 precisa colocar %.2f
 */
