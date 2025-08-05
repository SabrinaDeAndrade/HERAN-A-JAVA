package Exemplo05;

public class Main {
        public static void main(String[] args) {
            Retangulo ret = new Retangulo(10, 5);
            Triangulo tri = new Triangulo(8, 4);

            System.out.println("Área do Retângulo: " + ret.calcular_area());
            System.out.println("Área do Triângulo: " + tri.calcular_area());
        }
    }

