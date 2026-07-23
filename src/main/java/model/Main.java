package model;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        CadastroBanco cadastro = new CadastroBanco();
        Banco banco = new Banco();



        while (true) {

            System.out.println("-------------------------------------------------------");
            System.out.println("Banco Horizonte - A sua confianca, nosso compromisso!");
            System.out.println("-------------------------------------------------------");
            System.out.println("1 - Entrar");
            System.out.println("2 - Criar conta");
            System.out.println("3 - Sair");
            int opcaoUsuarioLogin = 0;

            try {
                opcaoUsuarioLogin = scanner.nextInt();
                scanner.nextLine();
                if (opcaoUsuarioLogin > 3 || opcaoUsuarioLogin < 1) {
                    System.out.println("Digite uma opcao valida");
                    continue;
                }
            } catch (Exception e) {
                System.out.println("Digite uma opcao valida");
                scanner.nextLine();
                continue;
            }

            switch (opcaoUsuarioLogin) {
                case 1:
                    System.out.println("Digite seu CPF/CNPJ:");

                    String documentoUsuario =
                            scanner.nextLine().replaceAll("[^0-9]", "");

                    if (documentoUsuario.isEmpty()) {
                        System.out.println("Digite um CPF/CNPJ válido.");
                        break;
                    }

                    Cliente clienteEncontrado =
                            banco.procurarCliente(documentoUsuario);

                    if (clienteEncontrado != null) {
                        System.out.println(
                                "Bem-vindo, " + clienteEncontrado.getNome()
                        );

                        abrirMenuCliente(
                                scanner,
                                cadastro,
                                clienteEncontrado.getConta(),
                                clienteEncontrado
                        );
                    }

                    break;

                case 2:
                    cadastro.Cadastro();

                    Cliente clienteCriado = cadastro.getClienteCadastrado();

                    if (clienteCriado != null) {
                        abrirMenuCliente(
                                scanner,
                                cadastro,
                                clienteCriado.getConta(),
                                clienteCriado
                        );
                    }

                    break;

                case 3:
                    return;
            }
        }
    }

    private static void abrirMenuCliente(
            Scanner scanner,
            CadastroBanco cadastro,
            OperacoesBanco conta,
            Cliente cliente) {
        while (true) {
            System.out.println("Menu:");
            System.out.println("Ola" + cliente.getNome());
            System.out.println("1 - Consultar Saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Mostrar meu dados");
            System.out.println("5 - Sair");

            int opcaoUsuario = 0;

            try {
                opcaoUsuario = scanner.nextInt();
                scanner.nextLine();

                if (opcaoUsuario < 1 || opcaoUsuario > 5) {
                    System.out.println("Digite uma opcao valida");
                    continue;
                }
            } catch (Exception e) {
                System.out.println("Erro: Digite apenas numeros!");
                scanner.nextLine();
                continue;
            }

            switch (opcaoUsuario) {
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
                    cadastro.mostrarDadosCliente(cliente);
                    break;

                case 5:
                    return;
            }
        }
    }
}
