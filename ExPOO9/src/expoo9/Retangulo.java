
package expoo9;


public class Retangulo {
    int largura;
    int altura;
    
    void calcularArea(){
      int calculo = largura * altura;
        System.out.println("A área do retangulo é " + calculo);
    }
    
    void calcularPerimetro(){
      int calculo = (largura + altura) * 2;
        System.out.println("O perímetro do retangulo é " + calculo);
    }
    
}
