package Exemplo03;

public class Aviao extends Veiculo{
    private String companhia_aerea;

    public Aviao(String marca, int ano, String companhia_aerea) {
        super(marca, ano);
        this.companhia_aerea = companhia_aerea;

    }
    @Override
    public String detalhes() {
        return "Marca: "+getMarca()+"Ano: "+getAno()+"Companhia Aérea: "+companhia_aerea;

    }
}
