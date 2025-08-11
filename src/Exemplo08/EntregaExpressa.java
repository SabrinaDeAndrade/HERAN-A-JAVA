package Exemplo08;

public class EntregaExpressa extends Entrega {
    @Override
    public double calcularFrete(double peso, double distancia) {
        return (peso * distancia) / 4;
    }
}
