
package expoo6;


public class Celular {
    
    String marca;
    int bateria;
    boolean ligado;
    
    void ligar(){
      ligado = true;
        System.out.println("Você ligou o celular!");
    }
    
    void desligar(){
      ligado = false;
        System.out.println("Você desligou o celular");
    }
    
    void userBateria(int consumo){
        if (ligado == true && consumo <= bateria) {
            bateria -=  consumo;
        } else if (ligado == false) {
            System.out.println("O celular está desligado");
        } else if (consumo > bateria) {
            System.out.println("Bateria insuficiente");
        }
        
    }
    
    void status(){
        System.out.println("Você tem %" + bateria + " de bateria");
        
    }
    
}
