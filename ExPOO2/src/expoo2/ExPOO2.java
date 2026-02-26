
package expoo2;


public class ExPOO2 {

   
    public static void main(String[] args) {
        
        Carro ObjCarro = new Carro();
        
        ObjCarro.marca = "Volkswagen";
        ObjCarro.modelo = "Gol";
        
        ObjCarro.status();
        ObjCarro.ligar();
        ObjCarro.status();
        
    }
    
}
