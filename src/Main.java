import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        OperacoesBanco conta = new OperacoesBanco();
        PessoaFisica pf = new PessoaFisica();
        PessoaJuridica pj = new PessoaJuridica();
        CadastroBanco cadastro = new CadastroBanco();
        Banco banco = new Banco();

        while (true) {

            System.out.println("-------------------------------------------------------");
            System.out.println("Banco Horizonte - A sua confiança, nosso compromisso!");
            System.out.println("-------------------------------------------------------");
            System.out.println("1 - Entrar");
            System.out.println("2 - Criar conta");
            System.out.println("3 - Sair");
            int opcaoUsuarioLogin = scanner.nextInt();

            if (opcaoUsuarioLogin > 3 || opcaoUsuarioLogin < 1) {
                System.out.println("Digite uma opção válida");
                continue;
            }

            switch (opcaoUsuarioLogin) {
                case 1:
                    
                    System.out.println("Digite seu CPF:");
                    String CpfUsuario = scanner.toString();
                    if (CpfUsuario == null) {
                        System.out.println("Digite um cpf válido");
                        break;
                    }
                    Banco.procurarCliente(CpfUsuario);
                    
                break;
                case 2:
                    cadastro.Cadastro();

                    Cliente clienteCriado = cadastro.getClienteCadastrado();
                    banco.adicionarCliente(clienteCriado);
                    banco.listarClientes();
                    break;

                case 3:
                    return;
            }

        }

        /*
         * while () {
         * System.out.println("Menu:");
         * System.out.println("Olá " + cadastro.getClienteCadastrado().getName());
         * System.out.println("1 - Consultar Saldo");
         * System.out.println("2 - Depositar");
         * System.out.println("3 - Sacar");
         * System.out.println("4 - Mostrar meu dados");
         * System.out.println("5 - Sair");
         * System.out.print("Escolha uma opção: ");
         * 
         * int OpcaoUsuario = scanner.nextInt();
         * scanner.nextLine();
         * 
         * if (OpcaoUsuario < 1 || OpcaoUsuario > 4) {
         * System.out.println("Digite uma opção válida");
         * }
         * 
         * switch (OpcaoUsuario) {
         * 
         * case 1:
         * conta.consultarSaldo();
         * break;
         * 
         * case 2:
         * conta.DepositarSaldo();
         * break;
         * 
         * case 3:
         * conta.SacarSaldo();
         * break;
         * 
         * case 4:
         * cadastro.mostrarDadosCliente();
         * break;
         * 
         * case 5:
         * return;
         * 
         * }
         * 
         * }
         */
    }
}