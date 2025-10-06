package Exercicio2;

class ProcessadorCartaoCredito implements ProcessadorPagamento {
    @Override
    public void processar(double valor) {
        System.out.println("Processando pagamento com CARTÃO DE CRÉDITO");
        System.out.println("Valor: R$ " + String.format("%.2f", valor));
        System.out.println("Validando dados do cartão...");
        System.out.println("Autorizando transação...");
        System.out.println("Pagamento aprovado!\n");
    }
    
    @Override
    public String obterTipo() {
        return "Cartão de Crédito";
    }
}