public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro("Toyota", "Corolla", 2020);
        Carro carro2 = new Carro();

        carro1.exibir();
        carro2.exibir();

        // Com parâmetros: o objeto já nasce com dados reais definidos pelo programador.
        // Sem parâmetros: o objeto nasce com valores padrão ("Desconhecido" e 0),
        // útil quando os dados ainda não estão disponíveis no momento da criação.
    }
}