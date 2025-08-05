package Exemplo02;

public class Cuidados {
    public String tipoSolo;
    public double qntdAgua;
    public double temperaturaIdeal;

    public Cuidados(double temperaturaIdeal, double qntdAgua, String tipoSolo) {
        this.temperaturaIdeal = temperaturaIdeal;
        this.qntdAgua = qntdAgua;
        this.tipoSolo = tipoSolo;
    }

    public void setTipoSolo(String tipoSolo) {
        this.tipoSolo = tipoSolo;
    }

    public void setQntdAgua(double qntdAgua) {
        this.qntdAgua = qntdAgua;
    }

    public void setTemperaturaIdeal(double temperaturaIdeal) {
        this.temperaturaIdeal = temperaturaIdeal;
    }
}
