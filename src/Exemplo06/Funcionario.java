package Exemplo06;

public class Funcionario {
    private String nome;
    private double salario;
    private double carga_horaria;

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public void setCarga_horaria(double carga_horaria) {
        this.carga_horaria = carga_horaria;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public double getCarga_horaria() {
        return carga_horaria;
    }

    public Funcionario(String nome, double carga_horaria, double salario) {
        this.nome = nome;
        this.carga_horaria = carga_horaria;
        this.salario = salario;
    }

    public double CalcularSalario (){
        return (salario / carga_horaria);
            }
}


