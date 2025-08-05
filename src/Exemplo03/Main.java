package Exemplo03;

public class Main {

    public static void main(String[] args) {
        Carro carro = new Carro("Fiat", 2002, "Uno");
        Aviao aviao = new Aviao("Boing", 1985, "Latam");

        System.out.println(carro.detalhes());
        System.out.println(aviao.detalhes());
    }
}
