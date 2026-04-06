public class Main {
    public static void main(String[] args) {
        // a) Criando dois objetos e atribuindo valores diretamente nos atributos
        Carro carro1 = new Carro();
        carro1.marca = "Toyota";
        carro1.modelo = "Corolla";
        carro1.ano = 2020;

        Carro carro2 = new Carro();
        carro2.marca = "Honda";
        carro2.modelo = "Civic";
        carro2.ano = 2018;

        // b) Imprimindo os dados de cada carro no console
        System.out.println("Carro 1: " + carro1.marca + " " + carro1.modelo + " " + carro1.ano);
        System.out.println("Carro 2: " + carro2.marca + " " + carro2.modelo + " " + carro2.ano);
    }
}