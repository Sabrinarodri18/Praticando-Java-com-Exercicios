public class ZerandoSaldo {
    double conta;

    void exibirSaldo() {
        System.out.printf("Saldo atual: R$ %.2f%n", conta);
    }

    void zerarSaldo() {
        conta = 0.0;
    }

    public static void main(String[] args) {
        ZerandoSaldo Saldo = new ZerandoSaldo();
        Saldo.conta = 1750;

        Saldo.exibirSaldo();
        Saldo.zerarSaldo();
        Saldo.exibirSaldo();
    }
}

/* Programa que implementa um método que mostra o saldo atual formatado.*/