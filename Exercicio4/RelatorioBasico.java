package Exercicio4;

import java.util.List;

/**
 * Implementação básica do relatório (Concrete Component do padrão Decorator).
 * Contém apenas a funcionalidade essencial: listar pedidos.
 * 
 * PRINCÍPIO SOLID: Responsabilidade Única (SRP)
 * Esta classe tem apenas uma responsabilidade: gerar a listagem básica de pedidos.
 * 
 * PADRÃO: Concrete Component do Decorator Pattern
 * JUSTIFICATIVA: É o objeto base ao qual decorators podem adicionar funcionalidades.
 */
public class RelatorioBasico implements Relatorio {
    private List<Pedido> pedidos;
    
    /**
     * Construtor do relatório básico
     * @param pedidos Lista de pedidos a serem incluídos no relatório
     */
    public RelatorioBasico(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }
    
    @Override
    public String gerar() {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("       RELATÓRIO DE VENDAS BÁSICO       \n");
        sb.append("========================================\n\n");
        sb.append("Total de pedidos: ").append(pedidos.size()).append("\n\n");
        
        // Lista todos os pedidos
        for (Pedido pedido : pedidos) {
            sb.append(pedido.toString()).append("\n");
        }
        
        sb.append("\n========================================\n");
        return sb.toString();
    }
    
    @Override
    public List<Pedido> getPedidos() {
        return pedidos;
    }
}
