
package contaenergia;

public class ContaEnergia {

    public static void main(String[] args) {

        ContaE conta = new ContaE("Yuri", 123456, 250, 180.50);

        conta.setConsumoKwh(300);
        
        conta.getConsumoKwh();
        conta.getNomeCliente();
        conta.getNumeroInstalacao();
        conta.getValorConta();
        
    }
    
}
