
package alunocurso;


public class Curso {
    
    private String nome;
    private String curso;
    private int semestre;
    private int matricula;

    public Curso(String nome, String curso, int semestre, int matricula) {
        this.nome = nome;
        this.curso = curso;
        this.semestre = semestre;
        this.matricula = matricula;
    }

    public String getNome() {
        System.out.println("O nome do Aluno é: " + nome);
        return nome;
    }

    public String getCurso() {
        System.out.println("O curso é: " + curso);
        return curso;
    }

    public int getSemestre() {
        return semestre;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void setSemestre(int semestre) {
        if (semestre > 0) {
        this.semestre = semestre;
        } else {
            System.out.println("Semestre inválido");
        }
    }

    public void setMatricula(int matricula) {
        if (matricula > 0) {
        this.matricula = matricula;
        } else {
            System.out.println("Matricula inválida");
        }
    }
    
}
