
package expoo2;

public class Carro {
    
    String marca;
    String modelo;
    boolean ligado;
    
    void ligar(){
    
        ligado = true;
        
    }
    
    void desligar(){
    
        ligado = false;
        
    }
    
    void status(){
    
        if(ligado == true) {
            System.out.println("O carro está ligado");
        } else {
            System.out.println("O carro está desligado");
        }
        
    }
    
}
