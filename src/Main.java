public class Main {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("João", "joao@email.com", "(65) 99999-1111");
        Cliente c2 = new Cliente("Maria", "maria@email.com");
        Cliente c3 = new Cliente("Carlos");

        c1.exibir();
        c2.exibir();
        c3.exibir();

        System.out.println("Total de clientes: " + Cliente.totalClientes);
    }
}