public class resumoLivro {
    String title;
    String author;
    int pages;

    void exibirInformacoes() {
        System.out.printf("%s de %s com %d páginas",
                title, author, pages);
    }

    public static void main(String[] args) {
        resumoLivro livro = new resumoLivro();
        livro.title = "As coisas que você só vê quando desacelera";
        livro.author = "Haemin Sunim";
        livro.pages = 256;
        livro.exibirInformacoes();
       /* System.out.println(); pula linha*/
    }
}
