package Exercicio4;

import java.util.List;

/**
 * Decorator que adiciona estatísticas de faturamento ao relatório.
 * 
 * PADRÃO: Concrete Decorator do Decorator Pattern
 * RESPONSABILIDADE: Calcular e adicionar estatísticas (total, média, maior e menor venda)
 * 
 * VANTAGEM: Pode ser adicionado ou removido sem alterar o RelatorioBasico
 */
public class RelatorioComEstatisticas extends RelatorioDecorator {
    
    public RelatorioComEstatisticas(Relatorio relatorio) {
        super(relatorio);
    }
    
    @Override
    public String gerar() {
        // Obtém o relatório base
        String relatorioBase = relatorioDecorado.gerar();
        
        // Adiciona estatísticas
        String estatisticas = gerarEstatisticas();
        
        // Insere as estatísticas antes da linha final de fechamento
        return relatorioBase.replace(
            "========================================\n",
            estatisticas + "========================================\n"
        );
    }
    
    /**
     * Calcula estatísticas de faturamento
     * @return String formatada com as estatísticas
     */
    private String gerarEstatisticas() {
        List<Pedido> pedidos = getPedidos();
        
        if (pedidos.isEmpty()) {
            return "\n--- ESTATÍSTICAS ---\nNenhum pedido para análise.\n\n";
        }
        
        double total = 0;
        double maior = Double.MIN_VALUE;
        double menor = Double.MAX_VALUE;
        
        for (Pedido pedido : pedidos) {
            double valor = pedido.getValor();
            total += valor;
            if (valor > maior) maior = valor;
            if (valor < menor) menor = valor;
        }
        
        double media = total / pedidos.size();
        
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- ESTATÍSTICAS DE FATURAMENTO ---\n");
        sb.append(String.format("Total Faturado: R$ %.2f\n", total));
        sb.append(String.format("Ticket Médio: R$ %.2f\n", media));
        sb.append(String.format("Maior Venda: R$ %.2f\n", maior));
        sb.append(String.format("Menor Venda: R$ %.2f\n", menor));
        sb.append("\n");
        
        return sb.toString();
    }
}