import java.util.Scanner;

public class CadastroBanco {

    Scanner scanner = new Scanner(System.in);
    private Cliente clienteCadastrado;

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

                    System.out.println("Pessoa fisica cadastrada com sucesso!");
                    break;

                case "pj":
                    PessoaJuridica pj = new PessoaJuridica();

                    pj.CadastroPj();

                    clienteCadastrado = pj;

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
        }
    }

    public void validarCpf(PessoaFisica pf) {
        boolean cpfValido = false;

        while (!cpfValido) {
            System.out.println("Digite seu CPF (apenas numeros):");
            String cpf = scanner.nextLine();

            cpf = cpf.replaceAll("[^0-9]", "");

            if (cpf.length() != 11) {
                System.out.println("CPF deve ter 11 digitos. Tente novamente.");
            } else {
                cpfValido = true;
                pf.setCpf(cpf);
            }
        }
    }

    public void mostrarDadosCliente() {
        mostrarDadosCliente(clienteCadastrado);
    }

    public void mostrarDadosCliente(Cliente cliente) {
        if (cliente instanceof PessoaFisica) {
            PessoaFisica pf = (PessoaFisica) cliente;

            System.out.println("Nome: " + pf.getName());
            System.out.println("CPF: " + pf.getCpf());
            System.out.println("Nascimento: " + pf.getAge());
            System.out.println("Endereco: " + pf.getAddress());

        } else if (cliente instanceof PessoaJuridica) {
            PessoaJuridica pj = (PessoaJuridica) cliente;

            System.out.println("Nome: " + pj.getName());
            System.out.println("Telefone: " + pj.getPhone());
            System.out.println("CNPJ: " + pj.getCnpj());
            System.out.println("Razao Social: " + pj.getRazaoSocial());
        }
    }
}
