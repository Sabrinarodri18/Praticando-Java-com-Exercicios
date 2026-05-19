public class controleTemperatura {
    String setor;
    double temperatura;

    void verificarTemperatura() {
        if (temperatura > 37.5) {
            System.out.printf("Alerta: Temperatura acima do limite no setor %s!", setor);
        }
    }

    void exibirInformacoes() {
        System.out.printf("Sensor no local: %s%n", setor);
        System.out.printf("Sensor no local: %s%n", temperatura);
    }

    public static void main(String[] args) {
        controleTemperatura local = new controleTemperatura();
        local.setor = "Setor A";
        local.temperatura = 39.2;
        local.exibirInformacoes();

        controleTemperatura local2 = new controleTemperatura();
        local2.setor = "Setor B";
        local2.temperatura = 37.2;
        local2.exibirInformacoes();

        local.verificarTemperatura();
        local2.verificarTemperatura();
    }
}

/* o programa deve não apenas registrar a temperatura, mas também alertar quando as condições saírem do ideal  */