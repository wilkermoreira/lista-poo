public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.marca = "Toyota";
        carro1.modelo = "Corolla";
        carro1.ano = 2020;

        Carro carro2 = new Carro();
        carro2.marca = "Honda";
        carro2.modelo = "Civic";
        carro2.ano = 2018;

        carro1.exibir();
        carro2.exibir();

        int idade1 = carro1.idadeDoCarro();
        int idade2 = carro2.idadeDoCarro();
        System.out.println("Idade do carro 1: " + idade1 + " anos");
        System.out.println("Idade do carro 2: " + idade2 + " anos");
    }
}