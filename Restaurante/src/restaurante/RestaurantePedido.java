
package restaurante;


public class RestaurantePedido {
    
     private String nomeCliente;
    private String prato;
    private String bebida;
    private double valorTotal;

    public RestaurantePedido(String nomeCliente, String prato, String bebida, double valorTotal) {
        this.nomeCliente = nomeCliente;
        this.prato = prato;
        this.bebida = bebida;
        this.valorTotal = valorTotal;
    }

    public String getNomeCliente() {
        System.out.println("O nome do cliente é: " + nomeCliente);
        return nomeCliente;
    }

    public String getPrato() {
        System.out.println("O prato é: " + prato);
        return prato;
    }

    public String getBebida() {
        System.out.println("A bebida é: " + bebida);
        return bebida;
    }

    public double getValorTotal() {
        System.out.println("O valor total é: " + valorTotal);
        return valorTotal;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public void setPrato(String prato) {
        this.prato = prato;
    }

    public void setBebida(String bebida) {
        this.bebida = bebida;
    }

    public void setValorTotal(double valorTotal) {
        if (valorTotal > 0) {
        this.valorTotal = valorTotal;            
        } else {
            System.out.println("Valor inválido");
        }
    }
    
}
