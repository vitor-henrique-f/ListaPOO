
package smartphone;


public class Phone {
    
    private String modelo;
    private String fabricante;
    private int armazenamento;
    private double preco;

    public Phone(String modelo, String fabricante, int armazenamento, double preco) {
        this.modelo = modelo;
        this.fabricante = fabricante;
        this.armazenamento = armazenamento;
        this.preco = preco;
    }

    public String getModelo() {
        System.out.println("O modelo é: " + modelo);
        return modelo;
    }

    public String getFabricante() {
        System.out.println("O fabricante é: " + fabricante);
        return fabricante;
    }

    public int getArmazenamento() {
        System.out.println("O armazenamento é de: " + armazenamento);
        return armazenamento;
    }

    public double getPreco() {
        System.out.println("O preço é: " + preco);
        return preco;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public void setArmazenamento(int armazenamento) {
        if (armazenamento > 0) {
        this.armazenamento = armazenamento;
        } else {
            System.out.println("Armazenamento inválido");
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
