package Exercicio4;

import java.util.List;

/**
 * Classe abstrata base para todos os decorators de relatório.
 * Implementa a interface Relatorio e mantém uma referência ao relatório decorado.
 * 
 * PADRÃO: Decorator Base do Decorator Pattern
 * JUSTIFICATIVA: Fornece a estrutura comum para todos os decorators,
 * delegando chamadas ao objeto decorado e permitindo extensões específicas.
 * 
 * PRINCÍPIO SOLID: Open/Closed Principle (OCP)
 * Aberto para extensão (novos decorators) mas fechado para modificação.
 */
public abstract class RelatorioDecorator implements Relatorio {
    // Referência ao relatório que está sendo decorado (pode ser o básico ou outro decorator)
    protected Relatorio relatorioDecorado;
    
    /**
     * Construtor que recebe o relatório a ser decorado
     * @param relatorio Relatório base ou outro decorator
     */
    public RelatorioDecorator(Relatorio relatorio) {
        this.relatorioDecorado = relatorio;
    }
    
    /**
     * Delega a geração ao relatório decorado
     * Subclasses sobrescrevem este método para adicionar funcionalidades
     */
    @Override
    public String gerar() {
        return relatorioDecorado.gerar();
    }
    
    /**
     * Delega a obtenção de pedidos ao relatório decorado
     */
    @Override
    public List<Pedido> getPedidos() {
        return relatorioDecorado.getPedidos();
    }
}
