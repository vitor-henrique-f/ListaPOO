
package computador;


public class Comp {
    
     private String marca;
    private String processador;
    private int memoriaRAM;
    private double preco;

    public Comp(String marca, String processador, int memoriaRAM, double preco) {
        this.marca = marca;
        this.processador = processador;
        this.memoriaRAM = memoriaRAM;
        this.preco = preco;
    }

    public String getMarca() {
        System.out.println("A marca do computador é: " + marca);
        return marca;
    }

    public String getProcessador() {
        System.out.println("O processador do computador é: " + processador);
        return processador;
    }

    public int getMemoriaRAM() {
        System.out.println("A memória RAM do computador é: " + memoriaRAM);
        return memoriaRAM;
    }

    public double getPreco() {
        System.out.println("O preço do computador é: " + preco);
        return preco;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setProcessador(String processador) {
        this.processador = processador;
    }

    public void setMemoriaRAM(int memoriaRAM) {
        if (memoriaRAM > 0) {
           this.memoriaRAM = memoriaRAM;
        } else {
            System.out.println("Memoria inválida");
        }
    }

    public void setPreco(double preco) {
        if (preco > 0) {
           this.preco = preco;
        } else {
            System.out.println("Preço inválido");
        }
    }
    
}
