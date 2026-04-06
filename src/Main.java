public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro("Toyota", "Corolla", 2020);
        Carro carro2 = new Carro("Honda", "Civic", 2018);
        Carro carro3 = new Carro("Ford", "Ka", 2019);
        Carro carro4 = new Carro("Fiat", "Uno", 2015);
        Carro carro5 = new Carro();

        System.out.println("Total de carros: " + Carro.totalCarros);


    }
}