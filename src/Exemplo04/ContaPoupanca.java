package Exemplo04;

    public class ContaPoupanca extends ContaBancaria {
        private double taxa_juros;

        public ContaPoupanca(double saldo, String titular, double taxa_juros) {
            super(saldo, titular);
            this.taxa_juros = taxa_juros;
        }

        public double getTaxaJuros() {
            return taxa_juros;
        }

        public void setTaxaJuros(double taxa_juros) {
            this.taxa_juros = taxa_juros;
        }

        public void aplicar_juros() {
            double novoSaldo = getSaldo() + getSaldo() * taxa_juros;
            setSaldo(novoSaldo);
            System.out.println("Juros aplicados. Novo saldo: " + novoSaldo);
        }
        }


