
package computador;


public class Computador {

  
    public static void main(String[] args) {


        Comp pc = new Comp("Dell", "Intel i5", 16, 3500);

        pc.setPreco(3200);
        pc.getMarca();
        pc.getMemoriaRAM();
        pc.getPreco();
        pc.getProcessador();
        
    }
    
}
