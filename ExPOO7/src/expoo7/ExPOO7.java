
package expoo7;

import java.util.Scanner;


public class ExPOO7 {

  
    public static void main(String[] args) {

        Funcionario ObjFuncionario = new Funcionario();
        
        Scanner Scanner = new Scanner(System.in); 
        
        System.out.println("Insira o seu nome: ");
        ObjFuncionario.nome = Scanner.nextLine();
        System.out.println("Insira o seu salário: ");
        ObjFuncionario.salario = Scanner.nextInt();
        ObjFuncionario.aumentarSalario(500);
        ObjFuncionario.mostrarDados();
    }
    
}
