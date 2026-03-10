
package filme;

public class Filme {

   
    public static void main(String[] args) {

        Fil filme = new Fil("Interestelar", "Christopher Nolan", 169, 12);

        filme.setClassificacao(14);
        
        filme.getClassificacao();
        filme.getDiretor();
        filme.getDuracao();
        filme.getTitulo();

    }
    
}
