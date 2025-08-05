package Exemplo02;

public class Angiospermas extends Planta {
    private String tipoFruto;
    private String tipoFlor;
    private String corFlor;

    public Angiospermas(int id, String fruto, String habitat, String reproducao, String nomeCientifico, boolean medicinal, String regiaoEncontrada) {
        super(id, fruto, habitat, reproducao, nomeCientifico, medicinal, regiaoEncontrada);
    }
}
