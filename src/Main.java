import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ContaBancaria conta = new ContaBancaria();
        PessoaFisica pf = new PessoaFisica();
        PessoaJuridica pj = new PessoaJuridica();
        CadastroBanco cadastro = new CadastroBanco();
        Cliente cliente = cadastro.getClienteCadastrado();

        System.out.println("---------------------------------");
        System.out.println("Banco Horizonte - A sua confiança, nosso compromisso!");
        System.out.println("Faça seu cadastro agora mesmo!");
        System.out.println("---------------------------------");

        cadastro.Cadastro();

        while (cadastro.getClienteCadastrado() == null) {
            cadastro.Cadastro();
        }


        while (true) {
            System.out.println("Menu:");
            System.out.println("Olá " + cadastro.getClienteCadastrado().getName());
            System.out.println("1 - Consultar Saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Mostrar meu dados");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            int OpcaoUsuario = scanner.nextInt();
            scanner.nextLine();

            if (OpcaoUsuario <1 || OpcaoUsuario >4){
                System.out.println("Digite uma opção válida");
            }

            switch (OpcaoUsuario){

                case 1:
                    conta.consultarSaldo();
                break;

                case 2:
                    conta.DepositarSaldo();
                break;

                case 3:
                   conta.SacarSaldo();
                break;

                case 4:
                    cadastro.mostrarDadosCliente();
                    break;

                case 5:
                return;






        }






        }



    }
}