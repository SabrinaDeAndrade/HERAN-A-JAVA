package Exemplo05;

public class Triangulo extends Figura{
    private double base;
    private double altura;

    public void setBase(double base) {
        this.base = base;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }
    public Triangulo(double altura, double base) {
        this.altura = altura;
        this.base = base;
    }
    @Override
    public double calcular_area() {
        return (base * altura)/2;
}
}
