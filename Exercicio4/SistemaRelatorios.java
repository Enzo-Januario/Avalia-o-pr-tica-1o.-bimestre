package Exercicio4;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe principal que demonstra o uso do padrão Decorator
 * para criação flexível de relatórios.
 * 
 * DEMONSTRAÇÃO DO PADRÃO DECORATOR:
 * - Inicia com um relatório básico
 * - Adiciona funcionalidades dinamicamente conforme necessário
 * - Combina múltiplos decorators de forma flexível
 * 
 * PRINCÍPIOS SOLID APLICADOS:
 * - SRP: Cada classe tem uma responsabilidade única
 * - OCP: Aberto para extensão (novos decorators) mas fechado para modificação
 * - LSP: Decorators podem substituir o relatório base sem quebrar o código
 * - ISP: Interface Relatorio é enxuta e específica
 * - DIP: Dependemos da abstração (Relatorio) não de implementações concretas
 */
public class SistemaRelatorios {
    
    public static void main(String[] args) {
        // Criação de dados de exemplo
        List<Pedido> pedidos = criarPedidosExemplo();
        
        System.out.println(repetir("=", 80));
        System.out.println("DEMONSTRAÇÃO DO PADRÃO DECORATOR - SISTEMA DE RELATÓRIOS");
        System.out.println(repetir("=", 80));
        
        // 1. Relatório Básico (sem decorators)
        System.out.println("\n\n### EXEMPLO 1: Relatório Básico ###\n");
        Relatorio relatorioBasico = new RelatorioBasico(pedidos);
        System.out.println(relatorioBasico.gerar());
        
        // 2. Relatório com Estatísticas
        System.out.println("\n\n### EXEMPLO 2: Relatório com Estatísticas ###\n");
        Relatorio relatorioComEstatisticas = new RelatorioComEstatisticas(
            new RelatorioBasico(pedidos)
        );
        System.out.println(relatorioComEstatisticas.gerar());
        
        // 3. Relatório com Gráfico
        System.out.println("\n\n### EXEMPLO 3: Relatório com Gráfico ###\n");
        Relatorio relatorioComGrafico = new RelatorioComGrafico(
            new RelatorioBasico(pedidos)
        );
        System.out.println(relatorioComGrafico.gerar());
        
        // 4. Relatório Completo (múltiplos decorators combinados)
        System.out.println("\n\n### EXEMPLO 4: Relatório Completo (Estatísticas + Gráfico + PDF) ###\n");
        Relatorio relatorioCompleto = new RelatorioComExportacaoPDF(
            new RelatorioComGrafico(
                new RelatorioComEstatisticas(
                    new RelatorioBasico(pedidos)
                )
            ),
            "relatorio_vendas_2025.pdf"
        );
        System.out.println(relatorioCompleto.gerar());
        
        // 5. Outra combinação (Estatísticas + PDF, sem gráfico)
        System.out.println("\n\n### EXEMPLO 5: Combinação Personalizada (Estatísticas + PDF) ###\n");
        Relatorio relatorioPersonalizado = new RelatorioComExportacaoPDF(
            new RelatorioComEstatisticas(
                new RelatorioBasico(pedidos)
            ),
            "relatorio_estatisticas.pdf"
        );
        System.out.println(relatorioPersonalizado.gerar());
        
        demonstrarVantagensDoDecorator();
    }
    
    /**
     * Cria uma lista de pedidos para exemplo
     */
    private static List<Pedido> criarPedidosExemplo() {
        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(new Pedido("001", "João Silva", 1500.00, "01/10/2025"));
        pedidos.add(new Pedido("002", "Maria Santos", 2300.50, "01/10/2025"));
        pedidos.add(new Pedido("003", "Pedro Costa", 850.00, "02/10/2025"));
        pedidos.add(new Pedido("004", "Ana Oliveira", 3200.00, "02/10/2025"));
        pedidos.add(new Pedido("005", "Carlos Souza", 1100.75, "03/10/2025"));
        return pedidos;
    }
    
    /**
     * Demonstra as vantagens do padrão Decorator
     */
    private static void demonstrarVantagensDoDecorator() {
        System.out.println("\n\n" + repetir("=", 80));
        System.out.println("VANTAGENS DO PADRÃO DECORATOR NESTA IMPLEMENTAÇÃO");
        System.out.println(repetir("=", 80));
        System.out.println();
        System.out.println("1. FLEXIBILIDADE:");
        System.out.println("   - Funcionalidades podem ser adicionadas/removidas dinamicamente");
        System.out.println("   - Não é necessário criar subclasses para cada combinação");
        System.out.println();
        System.out.println("2. PRINCÍPIO OPEN/CLOSED (SOLID):");
        System.out.println("   - Sistema aberto para extensão (novos decorators)");
        System.out.println("   - Fechado para modificação (RelatorioBasico não muda)");
        System.out.println();
        System.out.println("3. RESPONSABILIDADE ÚNICA:");
        System.out.println("   - Cada decorator tem uma responsabilidade específica");
        System.out.println("   - Fácil manutenção e teste unitário");
        System.out.println();
        System.out.println("4. COMPOSIÇÃO EM VEZ DE HERANÇA:");
        System.out.println("   - Evita explosão de subclasses");
        System.out.println("   - Mais flexível que herança múltipla");
        System.out.println();
        System.out.println("5. REUTILIZAÇÃO:");
        System.out.println("   - Decorators podem ser reutilizados em diferentes combinações");
        System.out.println("   - Cada decorator funciona independentemente");
        System.out.println();
        System.out.println(repetir("=", 80));
    }
    
    /**
     * Método utilitário para repetir uma string N vezes
     * Compatível com Java 8+
     * @param str String a ser repetida
     * @param count Número de repetições
     * @return String repetida
     */
    private static String repetir(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
}
