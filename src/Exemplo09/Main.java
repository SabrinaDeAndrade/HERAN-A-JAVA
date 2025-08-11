package Exemplo09;

public class Main {
    public static void main(String[] args) {
        Poupanca poupanca = new Poupanca();
        Acao acao = new Acao();
        TesouroDireto tesouroDireto = new TesouroDireto();

        double valorInicial = 12000.00;
        int meses = 12;

        double resultadoPoupanca = poupanca.simulador(valorInicial, meses);
        double resultadoAcao = acao.simulador(valorInicial, meses);
        double resultadoTesouro = tesouroDireto.simulador(valorInicial, meses);

        System.out.println("* * *💰💲 R$ " + valorInicial + " renderá: 💰💲* * *");
        System.out.printf("* Poupança: R$ %.2f%n", resultadoPoupanca);
        System.out.printf("* Ações: R$ %.2f%n", resultadoAcao);
        System.out.printf("* Tesouro Direto: R$ %.2f%n", resultadoTesouro);
        System.out.println("* * * Em " + meses + " meses * * *");
    }
}
