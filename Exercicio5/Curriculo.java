package Exercicio5;

// Subclasse concreta representando um modelo de currículo
public class Curriculo extends Documento {

    public Curriculo(String titulo, String cor, String fonte, String logotipo) {
        super(titulo, cor, fonte, logotipo);
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("==== Modelo de Currículo ====");
        System.out.println("Título: " + titulo);
        System.out.println("Cor: " + cor);
        System.out.println("Fonte: " + fonte);
        System.out.println("Logotipo: " + logotipo);
        System.out.println("=============================");
    }
}
