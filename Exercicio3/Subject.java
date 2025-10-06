package Exercicio3;

public interface Subject {
    /**
     * Adiciona um observer à lista de inscritos
     * @param observer O observador que deseja receber notificações
     */
    void inscrever(Observer observer);
    
    /**
     * Remove um observer da lista de inscritos
     * @param observer O observador que não deseja mais receber notificações
     */
    void desinscrever(Observer observer);
    
    /**
     * Notifica todos os observers inscritos sobre uma mudança
     */
    void notificarObservers();
}
