package Exemplo08;

public class EntregaInternacional extends Entrega {
    @Override
    public double calcularFrete(double peso, double distancia) {
        return (peso * distancia) / 2;
    }
}
