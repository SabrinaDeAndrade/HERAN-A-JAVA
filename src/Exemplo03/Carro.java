package Exemplo03;

public class Carro extends Veiculo {
    private String modelo;

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getModelo() {
        return modelo;
    }

    public Carro(String marca, int ano, String modelo) {
        super(marca, ano);
        this.modelo = modelo;
    }
    @Override
    public String detalhes() {
        return "Marca: "+getMarca()+"Ano: "+getAno()+"Modelo: "+modelo;
    }
}

