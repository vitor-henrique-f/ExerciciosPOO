
package expoo7;

public class Funcionario {
    
    String nome;
    double salario;
    
    void aumentarSalario(double percentual){
      salario += percentual;
    }
    
    void mostrarDados(){
      System.out.println("O salario atual é: R$" + salario);
    }
    
}
