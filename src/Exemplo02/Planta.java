package Exemplo02;

import java.util.Random;

public abstract class Planta {
    private int id;
    private String fruto;
    private String habitat;
    private String reproducao;
    private String nomeCientifico;
    private boolean medicinal;
    private String regiaoEncontrada;
    private Cuidados cuidados;

    public Planta(int id, String fruto, String habitat, String reproducao, String nomeCientifico, boolean medicinal, String regiaoEncontrada) {
        this.id = new Random().nextInt(1000);
        this.fruto = fruto;
        this.habitat = habitat;
        this.reproducao = reproducao;
        this.nomeCientifico = nomeCientifico;
        this.medicinal = medicinal;
        this.regiaoEncontrada = regiaoEncontrada;
        this.cuidados = cuidados;
    }

    public void setRegiaoEncontrada(String regiaoEncontrada) {
        this.regiaoEncontrada = regiaoEncontrada;
    }

    public void setMedicinal(boolean medicinal) {
        this.medicinal = medicinal;
    }

    public void setNomeCientifico(String nomeCientifico) {
        this.nomeCientifico = nomeCientifico;
    }

    public void setReproducao(String reproducao) {
        this.reproducao = reproducao;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public void setFruto(String fruto) {
        this.fruto = fruto;
    }

    public void setId(int id) {
        this.id = id;
    }
}
