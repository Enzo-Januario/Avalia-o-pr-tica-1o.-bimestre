package Exercicio4;

/**
 * Decorator que adiciona um gráfico ASCII simples ao relatório.
 * 
 * PADRÃO: Concrete Decorator do Decorator Pattern
 * RESPONSABILIDADE: Criar visualização gráfica dos dados de vendas
 * 
 * OBSERVAÇÃO: Em um sistema real, isso poderia gerar gráficos reais
 * usando bibliotecas como JFreeChart. Aqui uso ASCII por simplicidade.
 */
public class RelatorioComGrafico extends RelatorioDecorator {
    
    public RelatorioComGrafico(Relatorio relatorio) {
        super(relatorio);
    }
    
    @Override
    public String gerar() {
        String relatorioBase = relatorioDecorado.gerar();
        String grafico = gerarGrafico();
        
        return relatorioBase.replace(
            "========================================\n",
            grafico + "========================================\n"
        );
    }
    
    /**
     * Gera um gráfico ASCII representando as vendas
     * @return String com o gráfico formatado
     */
    private String gerarGrafico() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- GRÁFICO DE VENDAS ---\n");
        
        // Encontra o valor máximo para normalização
        double max = 0;
        for (Pedido pedido : getPedidos()) {
            if (pedido.getValor() > max) {
                max = pedido.getValor();
            }
        }
        
        // Gera barras proporcionais
        for (Pedido pedido : getPedidos()) {
            int barras = (int) ((pedido.getValor() / max) * 50);
            sb.append(String.format("Pedido %-5s | ", pedido.getId()));
            for (int i = 0; i < barras; i++) {
                sb.append("█");
            }
            sb.append(String.format(" R$ %.2f\n", pedido.getValor()));
        }
        
        sb.append("\n");
        return sb.toString();
    }
}
