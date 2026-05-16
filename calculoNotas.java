public class calculoNotas {
    String nome;
    int nota1;
    int nota2;
    double media;

    void exibirNomeAluno() {
        System.out.printf("Aluno: %s%n", nome);
    }

    void exibirNotaAluno() {
        System.out.printf("Nota 1: %d%n", nota1);
        System.out.printf("Nota 2: %d%n", nota2);
    }

    void exibirMedia() {
        double media = (nota1 + nota2) / 2.0;
        System.out.printf("Média: %.1f%n", media);

        if (media >= 7.0){
            System.out.println("Aprovado!");
        } else {
            System.out.println("Reprovado");
            };
        }

    public static void main(String[] args) {
        calculoNotas aluno = new calculoNotas();
        aluno.nome = "Theo Luz";
        aluno.nota1 = 1;
        aluno.nota2 = 9;

        aluno.exibirNomeAluno();
        aluno.exibirNotaAluno();
        aluno.exibirMedia();
    }
}