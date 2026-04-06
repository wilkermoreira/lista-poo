import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Carro> carros = new ArrayList<>();

        Carro carro1 = new Carro();
        carro1.marca = "Toyota";
        carro1.modelo = "Corolla";
        carro1.ano = 2020;

        Carro carro2 = new Carro();
        carro2.marca = "Honda";
        carro2.modelo = "Civic";
        carro2.ano = 2018;

        Carro carro3 = new Carro();
        carro3.marca = "Ford";
        carro3.modelo = "Ka";
        carro3.ano = 2019;

        carros.add(carro1);
        carros.add(carro2);
        carros.add(carro3);

        for (Carro c : carros) {
            c.exibir();
        }
    }
}