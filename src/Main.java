import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // c) Vantagem do construtor: o objeto já nasce pronto e com dados válidos,
        // sem precisar chamar vários setters separadamente após a criação.
        ArrayList<Carro> carros = new ArrayList<>();

        carros.add(new Carro("Toyota", "Corolla", 2020));
        carros.add(new Carro("Honda", "Civic", 2018));
        carros.add(new Carro("Ford", "Ka", 2019));

        for (Carro c : carros) {
            c.exibir();
        }
    }
}