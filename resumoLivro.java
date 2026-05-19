public class resumoLivro {
    String titulo;
    String autor;
    int pag;

    void exibirInformacoes() {
        System.out.printf("%s de %s com %d páginas",
                titulo, autor, pag);
    }

    public static void main(String[] args) {
        resumoLivro livro = new resumoLivro();
        livro.titulo = "As coisas que você só vê quando desacelera";
        livro.autor = "Haemin Sunim";
        livro.pag = 256;
        livro.exibirInformacoes();
    }
}


/* programa que desenvolve uma estrutura que armazena dados de obras literárias e as exibe em um formato padronizado, facilitando a consulta por outros leitores */