
package expoo5;


public class Aluno {
    
    String nome;
    double nota1;
    double nota2;
    
    void calcularMedia(){
        nota2 = (nota1 += nota2) / 2;
        System.out.println("Sua média é " + nota2);
    }
    
    void verificarSituacao(){
        if (nota2 >= 7) {
            System.out.println("Aprovado!");
        } else if (nota2 >= 5) {
            System.out.println("Recuperação!");
        } else {
            System.out.println("Reprovado!");
        }
        
    }
    
}
