package Exemplo07;

public class Main {
    public static void main(String[] args) {
        Artista artista1 = new Musico();
        artista1.setNome("Freddie Mercury");
        ((Musico) artista1).setInstrumento("Piano");

        Artista artista2 = new Banda();
        artista2.setNome("QUEENS");
        ((Banda) artista2).setEstiloMusical("Rock");

        artista1.apresentar();
        artista2.apresentar();
    }
}
