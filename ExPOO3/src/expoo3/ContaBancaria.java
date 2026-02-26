
package expoo3;


public class ContaBancaria {
    
    String titular;
    double saldo;
    
    void depositar(double valor){
        saldo += valor;
        System.out.println("Você depositou R$" + valor);
    }
    
    void sacar(double valor){
        if(valor <= saldo){
            saldo -= valor;
            System.out.println("Você sacou R$" + valor);
        } else {
            System.out.println("Saldo insuficiente");
        }
    }
    
    void mostrarSaldo(){
        System.out.println("Saldo atual: R$" + saldo);
    }
    
}
