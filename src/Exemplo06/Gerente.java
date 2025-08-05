package Exemplo06;

public class Gerente extends Funcionario{
    private double bonus;

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public Gerente(String nome, double carga_horaria, double salario, double bonus) {
        super(nome, carga_horaria, salario);
        this.bonus = bonus;
    }

    @Override
    public double CalcularSalario() {
        return super.CalcularSalario()+bonus;
    }
}
