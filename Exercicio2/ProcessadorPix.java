package Exercicio2;

class ProcessadorPix implements ProcessadorPagamento {
    @Override
    public void processar(double valor) {
        System.out.println("Processando pagamento com PIX");
        System.out.println("Valor: R$ " + String.format("%.2f", valor));
        System.out.println("Gerando QR Code...");
        System.out.println("Chave PIX: pagamentos@plataforma.com.br");
        System.out.println("Aguardando confirmação...");
        System.out.println("Pagamento confirmado!\n");
    }
    
    @Override
    public String obterTipo() {
        return "PIX";
    }
}