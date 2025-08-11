package Exemplo07;

public class Musico extends Artista {
    private String instrumento;

    public String getInstrumento() {
        return instrumento;
    }

    public void setInstrumento(String instrumento) {
        this.instrumento = instrumento;
    }

    @Override
    public void apresentar() {
        System.out.println("O músico " + nome + " está tocando " + instrumento + "🎶");
    }
}
