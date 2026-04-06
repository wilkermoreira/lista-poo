public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro("Toyota", "Corolla", 2020);
        Carro carro2 = new Carro("Honda", "Civic", 1800); // ano inválido

        carro1.exibir();
        carro2.exibir();

        System.out.println("Ano do primeiro carro: " + Carro.ANO_PRIMEIRO_CARRO);

        
    }
}