
package expoo8;


public class ItemCantina {
    
    String nome;
    double preço;
    int quantidade;
    
    void vender(int qtd){
        if (qtd <= quantidade) {
            quantidade -= qtd;
            System.out.println("Você vendeu " + qtd + " " + nome + "s");
        } else {
            System.out.println("Estoque insuficiente");
        }
        
    }
    
    void mostrarDados(){
        System.out.println("Estoque atual: " + quantidade + " " + nome + "s");
        
    }
    
}
