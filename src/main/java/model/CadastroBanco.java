package model;

import persistence.Database;

import javax.xml.crypto.Data;
import java.util.Scanner;

public class CadastroBanco {

    Scanner scanner = new Scanner(System.in);
    private Cliente clienteCadastrado;
    private Database database = new Database();

    public Cliente getClienteCadastrado() {
        return clienteCadastrado;
    }

    public void Cadastro() {
        try {
            System.out.println("Cadastro como pf ou pj?");
            String opcaoLogin = scanner.nextLine().toLowerCase();

            switch (opcaoLogin) {

                case "pf":
                    PessoaFisica pf = new PessoaFisica();


                    pf.CadastroPF();
                    validarCpf(pf);

                    clienteCadastrado = pf;
                    database.adicionarCliente(clienteCadastrado);

                    System.out.println("Pessoa fisica cadastrada com sucesso!");
                    break;

                case "pj":
                    PessoaJuridica pj = new PessoaJuridica();


                    pj.CadastroPj();
                    validarCnpj(pj);

                    clienteCadastrado = pj;
                    database.adicionarCliente(clienteCadastrado);

                    System.out.println("Pessoa juridica cadastrada com sucesso!");
                    break;

                default:
                    clienteCadastrado = null;
                    System.out.println("Opcao invalida! Digite apenas 'pf' ou 'pj'.");
                    break;
            }
        } catch (Exception e) {
            System.out.println("Erro ao realizar cadastro: " + e.getMessage());
            e.printStackTrace();
            clienteCadastrado = null;
        }
    }

    public void validarCpf(PessoaFisica pf) {
        boolean cpfValido = false;

        while (!cpfValido) {
            System.out.println("Digite seu CPF (apenas numeros):");
            String cpf = scanner.nextLine();

            cpf = cpf.replaceAll("[^0-9]", "");

            if (cpf.length() != 11) {
                System.out.println("CPF deve ter 11 digitos, tente novamente.");
            } else {
                cpfValido = true;
                pf.setDocumento(cpf);
            }
        }
    }

    public void validarCnpj(PessoaJuridica pj) {
        boolean cnpjValido = false;

        while (!cnpjValido) {
            System.out.println("Digite seu CNPJ (apenas numeros):");
            String cnpj = scanner.nextLine();

            if (!isCnpjValido(cnpj)) {
                System.out.println("CNPJ invalido ou com formato incorreto. Tente novamente.");
            } else {
                cnpjValido = true;
                pj.setDocumento(cnpj.replaceAll("[^0-9]", ""));
                System.out.println("CNPJ validado com sucesso!");
            }
        }
    }
    
    public static boolean isCnpjValido(String cnpj) {

        cnpj = cnpj.replaceAll("[^0-9]", "");

        if (cnpj.length() != 14 ||
                cnpj.equals("00000000000000") || cnpj.equals("11111111111111") ||
                cnpj.equals("22222222222222") || cnpj.equals("33333333333333") ||
                cnpj.equals("44444444444444") || cnpj.equals("55555555555555") ||
                cnpj.equals("66666666666666") || cnpj.equals("77777777777777") ||
                cnpj.equals("88888888888888") || cnpj.equals("99999999999999")) {
            return false;
        }

        try {

            int soma = 0;
            int peso = 5;
            for (int i = 0; i < 12; i++) {
                int num = (int) (cnpj.charAt(i) - 48);
                soma += (num * peso);
                peso--;
                if (peso < 2)
                    peso = 9;
            }

            int resto = soma % 11;
            char digito13 = (resto < 2) ? '0' : (char) ((11 - resto) + 48);

            soma = 0;
            peso = 6;
            for (int i = 0; i < 13; i++) {
                int num = (int) (cnpj.charAt(i) - 48);
                soma += (num * peso);
                peso--;
                if (peso < 2)
                    peso = 9;
            }

            resto = soma % 11;
            char digito14 = (resto < 2) ? '0' : (char) ((11 - resto) + 48);

            return (digito13 == cnpj.charAt(12)) && (digito14 == cnpj.charAt(13));

        } catch (Exception e) {
            return false;
        }
    }

    public void mostrarDadosCliente() {
        mostrarDadosCliente(clienteCadastrado);
    }

    public void mostrarDadosCliente(Cliente cliente) {
        if (cliente instanceof PessoaFisica) {
            PessoaFisica pf = (PessoaFisica) cliente;

            System.out.println("Nome: " + pf.getNome());
            System.out.println("CPF: " + pf.getCpf());
            System.out.println("Nascimento: " + pf.getAge());
            System.out.println("Endereco: " + pf.getAddress());

        } else if (cliente instanceof PessoaJuridica) {
            PessoaJuridica pj = (PessoaJuridica) cliente;

            System.out.println("Nome: " + pj.getNome());
            System.out.println("Telefone: " + pj.getTelefone());
            System.out.println("CNPJ: " + pj.getCnpj());
            System.out.println("Razao Social: " + pj.getRazaoSocial());
        }
    }
}
