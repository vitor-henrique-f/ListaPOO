
package carroaluguel;


public class CarroAluguel {

    public static void main(String[] args) {


        CarroAlug carro = new CarroAlug("Civic", "Honda", 2022, 200.0);

        carro.setValorDiaria(250.0);
        
        carro.getAno();
        carro.getMarca();
        carro.getModelo();
        carro.getValorDiaria();
        
    }
    
}
