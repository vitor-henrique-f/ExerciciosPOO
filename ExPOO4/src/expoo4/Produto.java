
package expoo4;


public class Produto {
    String nome;
    double preco;
    int quantidadeEstoque;
    
    void vender(int quantidade){
      if(quantidade <= quantidadeEstoque){
          quantidadeEstoque -= quantidade;
          System.out.println("Você vendeu " + quantidade + " " + nome + "s");
      } else {
          System.out.println("Estoque insuficiente");
      }
    }
    
    void repor(int quantidade){
      quantidadeEstoque += quantidade;
      System.out.println("Você repôs " + quantidade + " " + nome + "s");
    }
    
    void mostrarEstoque(){
      System.out.println("Estoque atual: " + quantidadeEstoque + " " + nome + "s");
    }
    
}
