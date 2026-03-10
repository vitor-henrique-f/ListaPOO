
package restaurante;


public class Restaurante {

   
    public static void main(String[] args) {


        RestaurantePedido pedido = new RestaurantePedido("Yuri", "Hambúrguer", "Refrigerante", 45.0);

        pedido.setBebida("Suco");
        
        pedido.getBebida();
        pedido.getNomeCliente();
        pedido.getPrato();
        pedido.getValorTotal();

    }
    
}
