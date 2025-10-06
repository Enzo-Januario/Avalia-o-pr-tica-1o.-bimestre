package Exercicio2;

public class SistemaPagamentos {
    
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE PROCESSAMENTO DE PAGAMENTOS ===\n");
        
        // Simulando diferentes cenários de pagamento
        // O código cliente não conhece as classes concretas, apenas a interface
        
        // Cenário 1: Pagamento com cartão de crédito
        ProcessadorPagamento processador1 = 
            ProcessadorPagamentoFactory.criarProcessador(
                ProcessadorPagamentoFactory.TipoPagamento.CARTAO_CREDITO
            );
        processador1.processar(150.00);
        
        // Cenário 2: Pagamento com boleto
        ProcessadorPagamento processador2 = 
            ProcessadorPagamentoFactory.criarProcessador(
                ProcessadorPagamentoFactory.TipoPagamento.BOLETO
            );
        processador2.processar(250.50);
        
        // Cenário 3: Pagamento com PIX
        ProcessadorPagamento processador3 = 
            ProcessadorPagamentoFactory.criarProcessador(
                ProcessadorPagamentoFactory.TipoPagamento.PIX
            );
        processador3.processar(99.99);
        
        // Cenário 4: Configuração dinâmica via String (simulando config externa)
        System.out.println("--- CONFIGURAÇÃO DINÂMICA ---\n");
        String tipoPagamentoConfig = "PIX"; // Poderia vir de arquivo, BD, etc.
        ProcessadorPagamento processadorDinamico = 
            ProcessadorPagamentoFactory.criarProcessador(tipoPagamentoConfig);
        System.out.println("Processador configurado: " + processadorDinamico.obterTipo());
        processadorDinamico.processar(500.00);
        
        // Demonstrando polimorfismo
        System.out.println("--- DEMONSTRAÇÃO DE POLIMORFISMO ---\n");
        demonstrarPolimorfismo(ProcessadorPagamentoFactory.TipoPagamento.CARTAO_CREDITO, 1000.00);
        demonstrarPolimorfismo(ProcessadorPagamentoFactory.TipoPagamento.BOLETO, 2000.00);
        demonstrarPolimorfismo(ProcessadorPagamentoFactory.TipoPagamento.PIX, 3000.00);
    }
    
    // Método que demonstra o polimorfismo
    // Recebe qualquer ProcessadorPagamento e executa o processamento
    // Princípio SOLID: Dependency Inversion - depende de abstração, não de implementação
    private static void demonstrarPolimorfismo(
        ProcessadorPagamentoFactory.TipoPagamento tipo, 
        double valor
    ) {
        ProcessadorPagamento processador = ProcessadorPagamentoFactory.criarProcessador(tipo);
        System.out.println("Tipo selecionado: " + processador.obterTipo());
        processador.processar(valor);
    }
}