package Exercicio4;

import java.util.List;

/**
 * Interface base para todos os relatórios (Component do padrão Decorator).
 * Define o contrato que tanto o relatório básico quanto os decorators devem seguir.
 * 
 * PADRÃO: Component do Decorator Pattern
 * JUSTIFICATIVA: Esta interface permite que decorators e o componente concreto
 * sejam tratados de forma uniforme (Polimorfismo).
 */
public interface Relatorio {
    
    /**
     * Gera o conteúdo do relatório em formato de texto
     * @return String com o conteúdo formatado do relatório
     */
    String gerar();
    
    /**
     * Retorna a lista de pedidos associada ao relatório
     * @return Lista de pedidos
     */
    List<Pedido> getPedidos();
}
