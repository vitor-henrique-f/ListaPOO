
package funcionarioempresa;


public class FuncionarioEmpresa {

   
    public static void main(String[] args) {

        FuncionarioEmp f1 = new FuncionarioEmp("Ana", "Gerente", 3000, "Financeiro");
        FuncionarioEmp f2 = new FuncionarioEmp("Carlos", "Programador", 2000, "TI");
        FuncionarioEmp f3 = new FuncionarioEmp("Marina", "Analista", 2000, "RH");

        f1.getCargo();
        f1.getNome();
        f2.getCargo();
        f2.getNome();
        f3.getCargo();
        f3.getNome();
        
    }
        
    }
    

