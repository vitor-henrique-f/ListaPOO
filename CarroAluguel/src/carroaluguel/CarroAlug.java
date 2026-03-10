
package carroaluguel;


public class CarroAlug {
    
    private String modelo;
    private String marca;
    private int ano;
    private double valorDiaria;

    public CarroAlug(String modelo, String marca, int ano, double valorDiaria) {
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.valorDiaria = valorDiaria;
    }

    public String getModelo() {
        System.out.println("O modelo do carro é: " + modelo);
        return modelo;
    }

    public String getMarca() {
        System.out.println("A marca do carro é: " + marca);
        return marca;
    }

    public int getAno() {
        System.out.println("O ano do carro é: " + ano);
        return ano;
    }

    public double getValorDiaria() {
        System.out.println("O valor da díaria é: " + valorDiaria);
        return valorDiaria;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setAno(int ano) {
        if (ano > 1885) {
        this.ano = ano;    
        } else {
            System.out.println("Ano inválido");
        }
    }

    public void setValorDiaria(double valorDiaria) {
        if (valorDiaria > 0) {
        this.valorDiaria = valorDiaria;
        } else {
            System.out.println("Valor inválido");
        }
    }
    
}
