import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("1. Sacar");
        System.out.println("2. Depositar");
        System.out.println("3. Transferir");
        System.out.println("4. Consultar saldo");
        int saldo = 1000;
        Scanner leadB = new Scanner(System.in);
        int opcion = leadB.nextInt();
        
        switch (opcion) {
            case 1:
                System.out.println("Digite o Valor que deseja sacar:");
                int valorSaque = leadB.nextInt();
                if(valorSaque <= saldo){
                    saldo -= valorSaque;
                    System.out.println("Saque realizado com sucesso! Saldo atual: " + saldo);
                }

                else {
                    System.out.println("Saldo insuficiente para realizar o saque.");
                }
                break;
            case 2:
                System.out.println("Digite o valor para depositar:");
                int valorDeposito = leadB.nextInt();
                saldo += valorDeposito;
                System.out.println("Deposito realizado com sucesso! Saldo atual:" + saldo);
                break;
            case 3:
                System.out.println("Digite o valor para transferir:");
                int valorTransferencia = leadB.nextInt();
                if(valorTransferencia <= saldo){
                    saldo -= valorTransferencia;
                    System.out.println("Transferencia realizada com sucesso! Saldo atual: " + saldo);
                }
                else{
                    System.out.println("Saldo insuficiente para realizar a transferencia.");
                }
                break;
            case 4:
                System.out.println("Saldo atual:" + saldo);
                break;
                
            default:
                System.out.println("Opção inválida.");
        }
    }
}
