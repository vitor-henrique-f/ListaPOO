
package produtotecnologia;


public class ProdutoTecno {
    
private String nomeProduto;
private String marca;
private double preco;
private int quantidadeEstoque;

 public ProdutoTecno(String nome, String marca, double preco, int quantidade){
 this.nomeProduto = nome;
 
 this.marca = marca;
 
 if (preco > 0) {
         this.preco = preco;
     } else {
         System.out.println("Preço inválido");
     }
 
 if (quantidade >= 0) {
         this.quantidadeEstoque = quantidade;
     } else {
         System.out.println("Quantidade inválida");
     }
 
 }

 public void setNome(String nome){
   this.nomeProduto = nome;
}
 
 public void setMarca(String marca){
   this.marca = marca;
}
 
 public void setPreco(double preco){
     if (preco > 0) {
         this.preco = preco;
     } else {
         System.out.println("Preço inválido");
     }
}
 
 public void setQuantidade(int quantidade){
     if (quantidade >= 0) {
         this.quantidadeEstoque = quantidade;
     } else {
         System.out.println("Quantidade inválida");
     }
}
 
 public int getQuantidade(){
     return quantidadeEstoque;
 }
 
 public String getMarca(){
     return marca;
 }
 
 public String getNome(){
     return nomeProduto;
 }

 public double getPreco(){
     return preco;
 }
 
 public void exibirProduto(){
     System.out.println("Nome do produto: " + this.nomeProduto);
     System.out.println("Marca do produto: " + this.marca);
     System.out.println("Preço do produto: R$" + this.preco);
     System.out.println("Quantidade em estoque: " + this.quantidadeEstoque);
 }
 
 }
