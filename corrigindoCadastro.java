public class corrigindoCadastro {
    String nome;
    String cargo;
    int nivelDeAcesso;

    void exibirCadastro() {
        System.out.printf("Nome: %s%nCargo: %s%n", nome, cargo);
        System.out.printf("Nível de Acesso: %d", nivelDeAcesso);
    }

    void exibirCadastroAtualizado(String novoCargo, int novoNivel) {
        cargo = novoCargo;
        nivelDeAcesso = novoNivel;

        System.out.printf("Nome: %s%nCargo: %s%n", nome, novoCargo);
        System.out.printf("Nível de Acesso: %d%n", novoNivel);
    }

    public static void main(String[] args) {
        corrigindoCadastro colaborador = new corrigindoCadastro();
        colaborador.nome = "Sabrina Luz";
        colaborador.cargo = "Desenvolvedora FullStack Junior";
        colaborador.nivelDeAcesso = 3;

        // colaborador.exibirCadastro();
        colaborador.exibirCadastroAtualizado("Desenvolvedora FullStack Pleno", 5);
    }
}

/* programa que atualize o cargo e o nível de acesso de um funcionário o programa deve permitir essas alterações e mostrar as informações atualizadas. */
