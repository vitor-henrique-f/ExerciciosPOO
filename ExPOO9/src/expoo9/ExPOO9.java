
package expoo9;


public class ExPOO9 {

   
    public static void main(String[] args) {
     
        Retangulo ObjRet1 = new Retangulo();
        
        ObjRet1.altura = 10;
        ObjRet1.largura = 10;
        ObjRet1.calcularArea();
        ObjRet1.calcularPerimetro();
        
        Retangulo ObjRet2 = new Retangulo();
        
        System.out.println("");
        ObjRet2.altura = 20;
        ObjRet2.largura = 15;
        ObjRet2.calcularArea();
        ObjRet2.calcularPerimetro();
        
        Retangulo ObjRet3 = new Retangulo();
        
        System.out.println("");
        ObjRet3.altura = 50;
        ObjRet3.largura = 5;
        ObjRet3.calcularArea();
        ObjRet3.calcularPerimetro();
        
    }
    
}
