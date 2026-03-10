
package funcionarioempresa;


public class FuncionarioEmp {
    
    private String nome;
    private String cargo;
    private double salario;
    private String departamento;

    public FuncionarioEmp(String nome, String cargo, double salario, String departamento) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        this.departamento = departamento;
    }

    public String getNome() {
        System.out.println("O nome do funcionário é: "+ nome);
        return nome;
    }

    public String getCargo() {
        System.out.println("O cargo do funcionário é "+ cargo);
        return cargo;
    }

    public double getSalario() {
        return salario;
    }

    public String getDepartamento() {
        return departamento;
    }

    // Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void setSalario(double salario) {
        if (salario > 0) {
            this.salario = salario;
        } else {
            System.out.println("Salário inválido");
        }
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
}
