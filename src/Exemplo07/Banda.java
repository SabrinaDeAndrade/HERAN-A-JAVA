package Exemplo07;

public class Banda extends Artista {
    private String estiloMusical;

    public String getEstiloMusical() {
        return estiloMusical;
    }

    public void setEstiloMusical(String estiloMusical) {
        this.estiloMusical = estiloMusical;
    }

    @Override
    public void apresentar() {
        System.out.println("A banda " + nome + " está tocando " + estiloMusical);
    }
}
