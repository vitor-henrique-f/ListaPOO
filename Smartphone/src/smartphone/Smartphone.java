
package smartphone;


public class Smartphone {

    
    public static void main(String[] args) {

        Phone s1 = new Phone("Galaxy S21", "Samsung", 128, 3500);
        Phone s2 = new Phone("iPhone 13", "Apple", 128, 5000);

        s1.setArmazenamento(256);
        
        s1.getArmazenamento();
        s1.getFabricante();
        s1.getModelo();
        s1.getPreco();
        
        System.out.println(" ");
        
        s2.getArmazenamento();
        s2.getFabricante();
        s2.getModelo();
        s2.getPreco();

    }
    
}
