public class Carro {
    private String marca;
    private String modelo;
    private int ano;
    static int totalCarros = 0;
    static final int ANO_PRIMEIRO_CARRO = 1886;

    public Carro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        setAno(ano);
        totalCarros++;
    }

    public Carro() {
        this.marca = "Desconhecido";
        this.modelo = "Desconhecido";
        this.ano = 0;
        totalCarros++;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAno() { return ano; }
    public void setAno(int ano) {
        if (ano < ANO_PRIMEIRO_CARRO || ano > 2026) {
            System.out.println("Erro: ano inválido! Deve ser entre " + ANO_PRIMEIRO_CARRO + " e 2026.");
        } else {
            this.ano = ano;
        }
    }

    void exibir() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo + " | Ano: " + ano);
    }

    int idadeDoCarro() {
        return 2026 - ano;
    }

    static void imprimirTotal() {
        System.out.println("Total de carros: " + totalCarros);
    }
}