package Exercicio2;

class ProcessadorPagamentoFactory {
    
    // Enum para tipos de pagamento (type-safe)
    public enum TipoPagamento {
        CARTAO_CREDITO,
        BOLETO,
        PIX
    }
    
    // Factory Method - cria o processador apropriado baseado no tipo
    // Este método encapsula toda a lógica de instanciação
    public static ProcessadorPagamento criarProcessador(TipoPagamento tipo) {
        // Princípio SOLID: Open/Closed - fechado para modificação, 
        // mas pode ser estendido adicionando novos tipos
        switch (tipo) {
            case CARTAO_CREDITO:
                return new ProcessadorCartaoCredito();
            case BOLETO:
                return new ProcessadorBoleto();
            case PIX:
                return new ProcessadorPix();
            default:
                throw new IllegalArgumentException("Tipo de pagamento não suportado: " + tipo);
        }
    }
    
    // Método alternativo que aceita String (útil para configurações externas)
    public static ProcessadorPagamento criarProcessador(String tipoStr) {
        try {
            TipoPagamento tipo = TipoPagamento.valueOf(tipoStr.toUpperCase());
            return criarProcessador(tipo);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Tipo de pagamento inválido: " + tipoStr);
        }
    }
}