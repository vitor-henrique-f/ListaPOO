
package alunocurso;


public class AlunoCurso {

    public static void main(String[] args) {

        Curso aluno1 = new Curso("João", "Engenharia", 2, 2024001);
        Curso aluno2 = new Curso("Maria", "Direito", 1, 2024002);
        
        aluno1.getCurso();
        aluno1.getNome();
        System.out.println(" ");
        aluno2.getCurso();
        aluno2.getNome();

    }
    
}
