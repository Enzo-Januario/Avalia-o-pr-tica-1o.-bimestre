package Exercicio4;

public class Pedido {
    private String id;
    private String cliente;
    private double valor;
    private String data;
    
    /**
     * Construtor do pedido
     * @param id Identificador único do pedido
     * @param cliente Nome do cliente
     * @param valor Valor total do pedido
     * @param data Data do pedido no formato dd/MM/yyyy
     */
    public Pedido(String id, String cliente, double valor, String data) {
        this.id = id;
        this.cliente = cliente;
        this.valor = valor;
        this.data = data;
    }
    
    // Getters
    public String getId() { 
        return id; 
    }
    
    public String getCliente() { 
        return cliente; 
    }
    
    public double getValor() { 
        return valor; 
    }
    
    public String getData() { 
        return data; 
    }
    
    @Override
    public String toString() {
        return String.format("Pedido #%s - Cliente: %s - Valor: R$ %.2f - Data: %s",
                id, cliente, valor, data);
    }
}
