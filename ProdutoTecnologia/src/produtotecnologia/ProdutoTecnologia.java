
package produtotecnologia;


public class ProdutoTecnologia {

    
    public static void main(String[] args) {

        ProdutoTecno p1 = new ProdutoTecno("Refrigerante", "Coca-Cola", 12, 100);
        
        p1.exibirProduto();
        
        ProdutoTecno p2 = new ProdutoTecno("Refrigerante", "Sprite", 10, 90);
        
        System.out.println("");
        p2.exibirProduto();

    }
    
}
