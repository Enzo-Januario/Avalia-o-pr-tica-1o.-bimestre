package Exercicio3;

public class Noticia {
    private String titulo;
    private String conteudo;
    
    /**
     * Construtor da notícia
     * @param titulo Título da notícia
     * @param conteudo Conteúdo/descrição da notícia
     */
    public Noticia(String titulo, String conteudo) {
        this.titulo = titulo;
        this.conteudo = conteudo;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public String getConteudo() {
        return conteudo;
    }
    
    /**
     * Representação formatada da notícia
     * @return String formatada com título e conteúdo
     */
    @Override
    public String toString() {
        return "📰 " + titulo + "\n   " + conteudo;
    }
}
