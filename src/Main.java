public class Main {
    public static void main(String[] args) {
        // a) O código abaixo NÃO compila. Erro: "Cannot resolve symbol 'x'"
        // if (true) {
        //     int x = 10;
        // }
        // System.out.println(x);

        // b) Correção: declarar x fora do bloco if
        int x;
        if (true) {
            x = 10;
        } else {
            x = 0;
        }
        System.out.println(x);

        // c) Escopo é o trecho de código onde uma variável existe e pode ser usada.
        // No código original, x foi declarado DENTRO do bloco if { }.
        // Ao sair do bloco, x deixa de existir.
        // Por isso o System.out.println(x) fora do if gerava erro:
        // x simplesmente não existia naquele ponto do código.
    }
}