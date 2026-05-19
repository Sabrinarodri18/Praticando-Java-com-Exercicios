public class calculoNotas {
    String nome;
    int nota1;
    int nota2;
    double media;

    void exibirNomeAluno() {
        System.out.printf("Aluno: %s%n", nome);
    }

    void exibirNotaAluno(int Nota1, int Nota2) {
        nota1 = Nota1;
        nota2 = Nota2;

        System.out.printf("Nota 1: %d%n", Nota1);
        System.out.printf("Nota 2: %d%n", Nota2);

        /* Nesse método eu uso parâmetros (int Nota1 e int Nota2) para conseguir receber valores diferentes sempre que o método for chamado. Assim, não preciso deixar as notas fixas no código e posso atualizar os dados dinamicamente com mais facilidade. */
    }

    void exibirMedia() {
        double media = (nota1 + nota2) / 2.0;
        System.out.printf("Média: %.1f%n", media);

        if (media >= 7.0) {
            System.out.println("Aprovado!");
        } else {
            System.out.println("Reprovado");
        }
        ;
    }

    public static void main(String[] args) {
        calculoNotas aluno = new calculoNotas();
        aluno.nome = "Theo Luz";

        aluno.exibirNomeAluno();
        aluno.exibirNotaAluno(10, 10); // colocar as duas notas no parametro para o sistema calcular
        aluno.exibirMedia();
    }
}

/* programa que  cria uma solução que automatize o cálculo de médias e forneça rapidamente o resultado, eliminando a necessidade de cálculos manuais e reduzindo erros. */