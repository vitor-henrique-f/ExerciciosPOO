
package expoo3;


public class ExPOO3 {

    public static void main(String[] args) {
        
        ContaBancaria ObjConta = new ContaBancaria();
        
        ObjConta.titular = "Vitor";
        ObjConta.saldo = 50;
        
        ObjConta.depositar(20);
        ObjConta.sacar(45);
        ObjConta.mostrarSaldo();
        
    }
    
}
