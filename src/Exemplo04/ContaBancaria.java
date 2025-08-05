package Exemplo04;

public class ContaBancaria {
    private String titular;
    protected double saldo;

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public ContaBancaria(double saldo, String titular) {
        this.saldo = saldo;
        this.titular = titular;
    }
    public void ConsultarSaldo() {
        System.out.println("Querido " + titular + " seu saldo é: " + saldo);
    }
}
