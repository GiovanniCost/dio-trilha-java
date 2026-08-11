import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) throws Exception {
        int accountNumber;
        String agency;
        String customerName;
        double balance = 237.48;

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Digite o nome do cliente: ");
            customerName = sc.nextLine();
            
            System.out.print("Digite o número da agência: ");
            agency = sc.nextLine();
            
            System.out.print("Digite o número da conta: ");
            accountNumber = sc.nextInt();
            
           //System.out.print("Digite o saldo: ");
           // balance = sc.nextDouble();
            
            
            System.out.println("______________________________________________________________________________________________________________________________________________________________________________ ");
            
            System.out.println("Olá " + customerName + " obrigado por criar uma conta em nosso banco, sua agência é " + agency +", conta é " + accountNumber + "e seu saldo R$ "+ balance +" já está disponível para saque.");
        }
    }


}
