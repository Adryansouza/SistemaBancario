package app;

import model.Cliente;
import model.ContaBancaria;
import service.CadastroService;
import service.ClienteService;

import java.util.Scanner;

// Esta classe e a porta de entrada do programa: mostra os menus e chama as outras classes.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        CadastroService cadastro = new CadastroService();
        ClienteService clienteService = new ClienteService();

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
                    String documentoUsuario = scanner.nextLine().replaceAll("[^0-9]", "");

                    if (documentoUsuario.isEmpty()) {
                        System.out.println("Digite um CPF/CNPJ valido");
                        break;
                    }

                    Cliente clienteEncontrado = clienteService.procurarCliente(documentoUsuario);

                    if (clienteEncontrado != null) {
                        if (clienteEncontrado.getConta() == null) {
                            System.out.println("Conta bancaria nao encontrada para este cliente.");
                            break;
                        }

                        System.out.println("Bem-vindo, " + clienteEncontrado.getNome());
                        abrirMenuCliente(scanner, cadastro, clienteService, clienteEncontrado.getConta(),
                                clienteEncontrado);
                    }

                    break;

                case 2:
                    cadastro.Cadastro();

                    Cliente clienteCriado = cadastro.getClienteCadastrado();

                    if (clienteCriado != null) {
                        if (clienteCriado.getConta() == null) {
                            System.out.println("Conta bancaria nao foi criada.");
                            break;
                        }

                        abrirMenuCliente(
                                scanner,
                                cadastro,
                                clienteService,
                                clienteCriado.getConta(),
                                clienteCriado);
                    }

                    break;

                case 3:
                    return;
            }
        }
    }

    private static void abrirMenuCliente(
            Scanner scanner,
            CadastroService cadastro,
            ClienteService clienteService,
            ContaBancaria conta,
            Cliente cliente) {
        while (true) {
            System.out.println("========= MENU =========");
            System.out.println("Olá, " + cliente.getNome());
            System.out.println();
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Consultar extrato");
            System.out.println("3 - Realizar depósito");
            System.out.println("4 - Realizar saque");
            System.out.println("5 - Meus dados");
            System.out.println("6 - Alterar cadastro");
            System.out.println("7 - Sair da conta");

            int opcaoUsuario = 0;

            try {
                opcaoUsuario = scanner.nextInt();
                scanner.nextLine();

                if (opcaoUsuario < 1 || opcaoUsuario > 7) {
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

                    conta.consultarExtrato();
                    break;

                case 3:
                    conta.DepositarSaldo();
                    break;

                case 4:
                    conta.SacarSaldo();
                    break;

                case 5:
                    clienteService.mostrarDadosCliente(cliente);
                    break;

                case 6:
                    cadastro.atualizarCadastro(cliente);
                    break;
                case 7:
                    return;

            }
        }
    }
}
