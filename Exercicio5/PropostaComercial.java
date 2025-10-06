package Exercicio5;

public class PropostaComercial extends Documento {

    public PropostaComercial(String titulo, String cor, String fonte, String logotipo) {
        super(titulo, cor, fonte, logotipo);
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("==== Modelo de Proposta Comercial ====");
        System.out.println("Título: " + titulo);
        System.out.println("Cor: " + cor);
        System.out.println("Fonte: " + fonte);
        System.out.println("Logotipo: " + logotipo);
        System.out.println("=====================================");
    }
}
