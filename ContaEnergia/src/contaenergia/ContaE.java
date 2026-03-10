
package contaenergia;


public class ContaE {
    
    private String nomeCliente;
    private int numeroInstalacao;
    private double consumoKwh;
    private double valorConta;

    public ContaE(String nomeCliente, int numeroInstalacao, double consumoKwh, double valorConta) {
        this.nomeCliente = nomeCliente;
        this.numeroInstalacao = numeroInstalacao;
        this.consumoKwh = consumoKwh;
        this.valorConta = valorConta;
    }

    public String getNomeCliente() {
        System.out.println("O nome do cliente é: " + nomeCliente);
        return nomeCliente;
    }

    public int getNumeroInstalacao() {
        System.out.println("O numero de instalação é: " + numeroInstalacao);
        return numeroInstalacao;
    }

    public double getConsumoKwh() {
        System.out.println("O consumo de Kwh é: " + consumoKwh);
        return consumoKwh;
    }

    public double getValorConta() {
        System.out.println("O valor da conta é: " + valorConta);
        return valorConta;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public void setNumeroInstalacao(int numeroInstalacao) {
        if (numeroInstalacao > 0) {
        this.numeroInstalacao = numeroInstalacao;    
        } else {
            System.out.println("Número inválido");
        }
    }

    public void setConsumoKwh(double consumoKwh) {
        if (consumoKwh > 0) {
        this.consumoKwh = consumoKwh;
        } else {
            System.out.println("Consumo inválido");
        }
    }

    public void setValorConta(double valorConta) {
        if (valorConta > 0) {
        this.valorConta = valorConta;    
        } else {
            System.out.println("Valor inválido");
        }
    }
    
}
