public class Main {
    public static void main(String[] args) {
        Carro c1 = new Carro("Fiat", "Uno", 2020);
        Carro c2 = c1;
        c2.setModelo("Palio");

        System.out.println(c1.getModelo());
        System.out.println(c2.getModelo());

        
    }
}