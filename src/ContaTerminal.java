import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        
        Scanner leitor = new Scanner(System.in);
        int numero;
        String agencia;
        String nomeCliente;
        double saldo;

        System.out.println("===Seja Bem vindo ao RFZ Bank===\n\n");
        System.out.print("Por favor, digite o número da sua Agência: ");
        agencia = leitor.next();
        System.out.print("Por favor, digite o número da conta: ");
        numero = leitor.nextInt();
        System.out.println("Por favor, digite seu nome: ");
        nomeCliente = leitor.next();
        System.out.println("Por favor, digite o saldo que deseja depositar: ");
        saldo = leitor.nextDouble();

        System.out.printf("\n\n Olá, %s, obrigado por criar uma conta em nosso banco, sua agencia é %s, conta %d e seu saldo de R$ %.2f já está disponível para utilização!", nomeCliente, agencia, numero, saldo);
        leitor.close();
    }
}
