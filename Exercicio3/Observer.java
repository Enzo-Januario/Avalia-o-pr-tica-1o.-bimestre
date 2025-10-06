package Exercicio3;

public interface Observer {
    /**
     * Método chamado automaticamente quando o Subject notifica seus observers
     * 
     * @param topico Nome do tópico que publicou a notícia
     * @param noticia Conteúdo da notícia publicada
     */
    void atualizar(String topico, String noticia);
}
