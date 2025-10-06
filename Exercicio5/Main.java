package Exercicio5;

public class Main {
    public static void main(String[] args) {

        // Criação de um modelo base de currículo
        Curriculo modeloCurriculo = new Curriculo("Currículo Profissional", "Azul", "Arial", "LogoEmpresa.png");

        // Exibe o modelo original
        System.out.println("Modelo original:");
        modeloCurriculo.exibirInformacoes();

        // Criação de uma cópia personalizada usando o padrão Prototype
        Curriculo curriculoCliente = (Curriculo) modeloCurriculo.clone();
        curriculoCliente.setCor("Verde");
        curriculoCliente.setFonte("Times New Roman");
        curriculoCliente.setLogotipo("LogoCliente.png");

        // Exibe o modelo personalizado
        System.out.println("Cópia personalizada:");
        curriculoCliente.exibirInformacoes();

        // Outro exemplo com proposta comercial
        PropostaComercial modeloProposta = new PropostaComercial("Proposta de Serviços", "Cinza", "Calibri", "LogoEmpresa.png");
        PropostaComercial propostaCliente = (PropostaComercial) modeloProposta.clone();
        propostaCliente.setCor("Vermelho");
        propostaCliente.setLogotipo("LogoClienteProposta.png");

        System.out.println("Proposta original:");
        modeloProposta.exibirInformacoes();

        System.out.println("Proposta personalizada:");
        propostaCliente.exibirInformacoes();
    }
}
