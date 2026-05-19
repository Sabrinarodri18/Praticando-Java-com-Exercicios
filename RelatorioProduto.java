public class RelatorioProduto {
    String nome;
    double preco;
    int quantidade;

    void exibirInformacoes() {
        System.out.printf("Produto: %s - preco: %.2f - quantidade: %d",
                nome, preco, quantidade);
    }

    public static void main(String[] args) {
        RelatorioProduto produto1 = new RelatorioProduto();
        produto1.nome = "Computador";
        produto1.preco = 1000;
        produto1.quantidade = 1;
        produto1.exibirInformacoes();
        System.out.println(); /*pula linha*/

        RelatorioProduto produto2 = new RelatorioProduto();
        produto2.nome =  "Mouse";
        produto2.preco = 45.00;
        produto2.quantidade = 2;
        produto2.exibirInformacoes();
    }
}


/* Programa que cria um sistema que armazena as informações de cada item e gera um relatório para facilitar a gestão do estoque. */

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
