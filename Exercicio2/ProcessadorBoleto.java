package Exercicio2;

class ProcessadorBoleto implements ProcessadorPagamento {
    @Override
    public void processar(double valor) {
        System.out.println("Processando pagamento com BOLETO BANCÁRIO");
        System.out.println("Valor: R$ " + String.format("%.2f", valor));
        System.out.println("Gerando código de barras...");
        System.out.println("Código: 34191.79001 01043.510047 91020.150008 1 84300000012345");
        System.out.println("Boleto gerado com sucesso!\n");
    }
    
    @Override
    public String obterTipo() {
        return "Boleto Bancário";
    }
}