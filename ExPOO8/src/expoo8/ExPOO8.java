
package expoo8;

import java.util.Scanner;


public class ExPOO8 {

  
    public static void main(String[] args) {

        Scanner Scanner = new Scanner(System.in);
        
        ItemCantina ObjItem1 = new ItemCantina();
        
        System.out.println("Insira o nome do produto: ");
        ObjItem1.nome = Scanner.nextLine();
        System.out.println("Insira o preço do produto: ");
        ObjItem1.preço = Scanner.nextDouble();
        System.out.println("Insira a quantidade de produtos em estoque: ");
        ObjItem1.quantidade = Scanner.nextInt();
        ObjItem1.vender(101);
        ObjItem1.mostrarDados();
        
        ItemCantina ObjItem2 = new ItemCantina();
        
        System.out.println("Insira o nome do produto: ");        
        ObjItem2.nome = Scanner.nextLine();
        System.out.println("Insira o preço do produto: ");
        ObjItem2.preço = Scanner.nextDouble();
        System.out.println("Insira a quantidade de produtos em estoque: ");
        ObjItem2.quantidade = Scanner.nextInt();
        ObjItem2.vender(10);
        ObjItem2.mostrarDados();
        
    }
    
}
