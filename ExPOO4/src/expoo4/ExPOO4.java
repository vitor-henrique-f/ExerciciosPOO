
package expoo4;


public class ExPOO4 {

  
    public static void main(String[] args) {
        
        Produto ObjMostarda = new Produto();
        
        ObjMostarda.nome = "mostarda";
        ObjMostarda.preco = 10;
        ObjMostarda.quantidadeEstoque = 100;
        
        ObjMostarda.vender(70);
        ObjMostarda.repor(100);
        ObjMostarda.mostrarEstoque();
        
    }
    
}
