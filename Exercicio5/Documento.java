package Exercicio5;

public abstract class Documento implements Cloneable {

    protected String titulo;
    protected String cor;
    protected String fonte;
    protected String logotipo;

    public Documento(String titulo, String cor, String fonte, String logotipo) {
        this.titulo = titulo;
        this.cor = cor;
        this.fonte = fonte;
        this.logotipo = logotipo;
    }

    // Método abstrato que será implementado nas subclasses
    public abstract void exibirInformacoes();

    // Método clone — responsável por criar uma cópia do documento (padrão Prototype)
    @Override
    public Documento clone() {
        try {
            return (Documento) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Erro ao clonar o documento.", e);
        }
    }

    // Métodos para personalização do documento
    public void setCor(String cor) { this.cor = cor; }
    public void setFonte(String fonte) { this.fonte = fonte; }
    public void setLogotipo(String logotipo) { this.logotipo = logotipo; }
}
