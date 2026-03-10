
package livrobiblioteca;


public class LivroBiblio {

private String titulo;
private String autor;
private int numeroPaginas;
private int anoPublicacao;
  
public LivroBiblio(String titulo, String autor, int paginas){
  this.titulo = titulo;
  
  this.autor = autor;
  
  if (paginas > 0) {
        this.numeroPaginas = paginas;
    } else {
        System.out.println("Número de páginas inválido");
    }
  
  this.anoPublicacao = 0;
  
}

public void setTitulo(String titulo){
  this.titulo = titulo;
}

public void setAutor(String autor){
  this.autor = autor;
}

public void setPaginas(int paginas){
    if (paginas > 0) {
        this.numeroPaginas = paginas;
    } else {
        System.out.println("Número de páginas inválido");
    }
}

public void setAno(int ano){
    if (ano > 1455) {
        this.anoPublicacao = ano;
    } else {
        System.out.println("Ano inválido");
    }
}

public String getTitulo(){
    System.out.println("O título do livro é: " + titulo);
    return titulo;
}

public String getAutor(){
    System.out.println("O autor do livro é: " + autor);
    return autor;
}

public int getPaginas(){
    System.out.println("O numéro de páginas do livro é: " + numeroPaginas);
    return numeroPaginas;
}

public int getAno(){
    System.out.println("O ano de publicação do livro é: " + anoPublicacao);
    return anoPublicacao;
}

}
