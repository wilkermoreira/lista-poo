public class Carro {
    String marca;
    String modelo;
    int ano;

    void exibir() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo + " | Ano: " + ano);
    }

    int idadeDoCarro() {
        return 2026 - ano;
    }
}