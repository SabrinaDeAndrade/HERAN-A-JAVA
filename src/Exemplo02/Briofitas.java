package Exemplo02;

public class Briofitas extends Planta{
    private String Rizoma;

    public String getRizoma() {
        return Rizoma;
    }

    public void setRizoma(String rizoma) {
        Rizoma = rizoma;
    }

    public Briofitas(int id, String fruto, String habitat, String reproducao, String nomeCientifico, boolean medicinal, String regiaoEncontrada, String rizoma) {
        super(id, fruto, habitat, reproducao, nomeCientifico, medicinal, regiaoEncontrada);
        Rizoma = rizoma;
    }
}
