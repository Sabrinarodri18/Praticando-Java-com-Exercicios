import java.util.ArrayList;
import java.util.List;

public class controleDeTarefas {
    String descricao;
    boolean concluida;

    void mostrarTarefa() {
        if (concluida) {
            System.out.printf("Descrição: %s - Status: Concluída%n", descricao);
        } else {
            System.out.printf("Descrição: %s - Status: Pendente%n", descricao);
        }
    }

    public static void main(String[] args) {
        controleDeTarefas task1 = new controleDeTarefas();
        task1.descricao = "Ler um livro";
        task1.concluida = true;

        controleDeTarefas task2 = new controleDeTarefas();
        task2.descricao = "Estudar JAVA";
        task2.concluida = true;

        controleDeTarefas task3 = new controleDeTarefas();
        task3.descricao = "Ir a academia";
        task3.concluida = false;

        List<controleDeTarefas> lista = new ArrayList<>();
        lista.add(task1);
        lista.add(task2);
        lista.add(task3);

        for (controleDeTarefas t : lista) {
            t.mostrarTarefa();
        }
    }
}

/*programa de tarefas que registra uma descrição e um status que indique se já foi concluída ou não. */