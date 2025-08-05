package Exemplo02;

public class Gimnospermas extends Planta{
    private String cone;
    private boolean hasSementeExposta;

    public boolean isHasSementeExposta() {
        return hasSementeExposta;
    }

    public String getCone() {
        return cone;
    }

    public void setHasSementeExposta(boolean hasSementeExposta) {
        this.hasSementeExposta = hasSementeExposta;
    }

    public void setCone(String cone) {
        this.cone = cone;
    }

    public Gimnospermas(int id, String fruto, String habitat, String reproducao, String nomeCientifico, boolean medicinal, String regiaoEncontrada, String cone, boolean hasSementeExposta) {
        super(id, fruto, habitat, reproducao, nomeCientifico, medicinal, regiaoEncontrada);
        this.cone = cone;
        this.hasSementeExposta = hasSementeExposta;
    }
}
