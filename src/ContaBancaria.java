import java.util.Scanner;

public class ContaBancaria extends Cliente {
    Scanner scanner = new Scanner(System.in);
    private int saldo = 0;

    public int getSaldo() {
        return saldo;
    }

    public int setSaldo() {
        this.saldo = saldo;
        return 0;
    }

    public void DepositarSaldo() {
        System.out.println("Digite o valor a ser depositado: ");
        int valorDeposito = scanner.nextInt();
        if (valorDeposito > 0) {

            this.saldo += valorDeposito;
            System.out.println("Deposito concluído, seu saldo agora é de :" + saldo);

        }else {
            System.out.println("Digite um valor válido maior que R$1,00");

        }

    }

    public void ConsultarSaldo( int saldo){

        System.out.println("Seu saldo atual é de: R$"+saldo);

    }

    public void SacarSaldo(){

        System.out.println("Seu saldo atual é de: "+ saldo);
        System.out.println("--------------------------------");
        System.out.println("Digite o valor para saque:");
        int valorSaque = scanner.nextInt();

        if (valorSaque <= saldo){
            this.saldo -= valorSaque;
            System.out.println("Saque concluído com sucesso, seu saldo atual é de R$"+saldo);
        }
        else {
            System.out.println("Digite um valor válido");
        }
    }


}
