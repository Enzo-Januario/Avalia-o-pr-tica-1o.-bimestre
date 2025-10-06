package Exercicio3;

import java.util.ArrayList;
import java.util.List;

public class TopicoNoticia implements Subject {
    private String nomeTopico;
    private List<Observer> leitores; // Lista de observadores inscritos
    private Noticia ultimaNoticia;
    
    /**
     * Construtor do tópico
     * @param nomeTopico Nome do tópico (ex: "Política", "Esportes", "Tecnologia")
     */
    public TopicoNoticia(String nomeTopico) {
        this.nomeTopico = nomeTopico;
        this.leitores = new ArrayList<>();
    }
    
    /**
     * Adiciona um leitor à lista de inscritos
     * Implementação do padrão Observer
     * 
     * @param observer O leitor que deseja receber notificações deste tópico
     */
    @Override
    public void inscrever(Observer observer) {
        leitores.add(observer);
        System.out.println("✅ Leitor inscrito no tópico: " + nomeTopico);
    }
    
    /**
     * Remove um leitor da lista de inscritos
     * Permite que leitores cancelem suas inscrições dinamicamente
     * 
     * @param observer O leitor que deseja cancelar a inscrição
     */
    @Override
    public void desinscrever(Observer observer) {
        leitores.remove(observer);
        System.out.println("❌ Leitor desinscrito do tópico: " + nomeTopico);
    }
    
    /**
     * Notifica todos os leitores inscritos sobre a nova notícia
     * 
     * CORE DO PADRÃO OBSERVER:
     * Este método percorre a lista de observers e chama o método atualizar()
     * de cada um, permitindo que eles reajam à notificação de forma independente.
     * 
     * Vantagem: O tópico não precisa saber COMO cada leitor vai processar
     * a notificação, apenas que eles serão notificados.
     */
    @Override
    public void notificarObservers() {
        for (Observer leitor : leitores) {
            leitor.atualizar(nomeTopico, ultimaNoticia.toString());
        }
    }
    
    /**
     * Publica uma nova notícia e notifica automaticamente todos os inscritos
     * 
     * Este método demonstra o poder do padrão Observer:
     * Apenas uma chamada a publicarNoticia() resulta em notificações
     * automáticas para TODOS os leitores interessados, sem código manual
     * de iteração ou controle.
     * 
     * @param titulo Título da notícia
     * @param conteudo Conteúdo da notícia
     */
    public void publicarNoticia(String titulo, String conteudo) {
        this.ultimaNoticia = new Noticia(titulo, conteudo);
        System.out.println("\n🔔 Nova notícia publicada em [" + nomeTopico + "]");
        notificarObservers(); // Notificação automática!
    }
    
    public String getNomeTopico() {
        return nomeTopico;
    }
}
