
package filme;


public class Fil {
    
    private String titulo;
    private String diretor;
    private int duracao;
    private int classificacao;

    public Fil(String titulo, String diretor, int duracao, int classificacao) {
        this.titulo = titulo;
        this.diretor = diretor;
        this.duracao = duracao;
        this.classificacao = classificacao;
    }

    public String getTitulo() {
        System.out.println("O titulo do filme é: " + titulo);
        return titulo;
    }

    public String getDiretor() {
        System.out.println("O diretor do filme é: " + diretor);
        return diretor;
    }

    public int getDuracao() {
        System.out.println("A duração do filme é: " + duracao);
        return duracao;
    }

    public int getClassificacao() {
        System.out.println("A classificação do filme é: " + classificacao + " anos");
        return classificacao;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public void setDuracao(int duracao) {
        if (duracao > 0) {
        this.duracao = duracao;
        } else {
            System.out.println("Duração inválida");
        }
    }

    public void setClassificacao(int classificacao) {
        if (classificacao > 0) {
        this.classificacao = classificacao;           
        }
    }
    
}
