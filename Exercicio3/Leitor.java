package Exercicio3;

public class Leitor implements Observer {
    private String nome;
    
    /**
     * Construtor do leitor
     * @param nome Nome do leitor
     */
    public Leitor(String nome) {
        this.nome = nome;
    }
    
    /**
     * Método chamado automaticamente quando uma notícia é publicada
     * em qualquer tópico ao qual o leitor está inscrito
     * 
     * PADRÃO OBSERVER EM AÇÃO:
     * Este método é invocado pelo Subject (TopicoNoticia) através da
     * interface Observer, sem que o Subject precise conhecer os detalhes
     * de implementação desta classe.
     * 
     * Isso demonstra BAIXO ACOPLAMENTO: TopicoNoticia não depende de Leitor,
     * apenas da interface Observer.
     * 
     * @param topico Nome do tópico que publicou a notícia
     * @param noticia Conteúdo da notícia recebida
     */
    @Override
    public void atualizar(String topico, String noticia) {
        System.out.println("📧 [" + nome + "] recebeu notificação de [" + topico + "]:");
        System.out.println("   " + noticia);
    }
    
    public String getNome() {
        return nome;
    }
}
