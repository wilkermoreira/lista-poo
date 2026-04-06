import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Carro> carros = new ArrayList<>();

        Carro carro1 = new Carro();
        carro1.setMarca("Toyota");
        carro1.setModelo("Corolla");
        carro1.setAno(2020);

        Carro carro2 = new Carro();
        carro2.setMarca("Honda");
        carro2.setModelo("Civic");
        carro2.setAno(2018);

        Carro carro3 = new Carro();
        carro3.setMarca("Ford");
        carro3.setModelo("Ka");
        carro3.setAno(1800); 

        carros.add(carro1);
        carros.add(carro2);
        carros.add(carro3);

        for (Carro c : carros) {
            c.exibir();
        }
    }
}