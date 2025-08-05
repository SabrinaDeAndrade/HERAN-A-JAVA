package Exemplo06;

public class Vendedor extends Funcionario{
    private Double total_vendas;

    public void setTotal_vendas(Double total_vendas) {
        this.total_vendas = total_vendas;
    }

    public Double getTotal_vendas() {
        return total_vendas;
    }

    public Vendedor(String nome, double carga_horaria, double salario, Double total_vendas) {
        super(nome, carga_horaria, salario);
        this.total_vendas = total_vendas;
    }

    @Override
    public double CalcularSalario() {
        return super.CalcularSalario()+total_vendas;
    }
}
