public class multaPorAtraso {
    String titulo;
    int diasAtraso;

    double calcularMulta(){
      return diasAtraso * 2.50;
    }

    void exibirDiasDeAtraso(){
        double multa = calcularMulta(); 
        System.out.printf("Livro: %s | Multa por %d dias de atraso: %.2f%n", 
        titulo, diasAtraso, multa);
    }

    public static void main(String[] args) {
        multaPorAtraso livroAtrasado = new multaPorAtraso();
        livroAtrasado.titulo = "Carl Jung";
        livroAtrasado.diasAtraso = 5;

        livroAtrasado.exibirDiasDeAtraso();
    }
}

/*
 * programa calcula valor da multa de quando um livro é
 * devolvido com atraso
 */