package Exemplo04;

public class ContaCorrente extends ContaBancaria {
    private double limite_cheque_especial;

    public ContaCorrente(double saldo, String titular, double limite_cheque_especial) {
        super(saldo, titular);
        this.limite_cheque_especial = limite_cheque_especial;
    }

    public double getLimiteChequeEspecial() {
        return limite_cheque_especial;
    }

    public void setLimiteChequeEspecial(double limite_cheque_especial) {
        this.limite_cheque_especial = limite_cheque_especial;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo + limite_cheque_especial) {
            saldo -= valor;
            System.out.println("Saque de " + valor + " realizado na conta corrente.");
            return true;
        } else {
            System.out.println("Valor ultrapassa o saldo + limite do cheque especial.");
            return false;
        }
    }
}
