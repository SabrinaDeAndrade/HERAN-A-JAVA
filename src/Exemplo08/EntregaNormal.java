package Exemplo08;

public class EntregaNormal extends Entrega {
    @Override
    public double calcularFrete(double peso, double distancia) {
        return (peso * distancia) / 5;
    }
}
