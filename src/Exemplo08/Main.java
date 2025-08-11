package Exemplo08;

public class Main {
    public static void main(String[] args) {
        Entrega normal = new EntregaNormal();
        Entrega expressa = new EntregaExpressa();
        Entrega internacional = new EntregaInternacional();

        double peso = 5.0;
        double distancia = 100.0;

        System.out.println("Entrega normal: R$ " + normal.calcularFrete(peso, distancia));
        System.out.println("Entrega expressa: R$ " + expressa.calcularFrete(peso, distancia));
        System.out.println("Entrega internacional: R$ " + internacional.calcularFrete(peso, distancia));
    }
}
