import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CadastroBanco {

    Scanner scanner = new Scanner(System.in);
    private Cliente clienteCadastrado;
    List<PessoaJuridica> ClientesPj = new ArrayList<>();
    List<PessoaFisica> ClientesPf = new ArrayList<>();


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

                    ClientesPf.add(pf);

                    System.out.println("Pessoa física cadastrada com sucesso!");

                    break;

                default:
                    System.out.println("Opção inválida! Digite apenas 'pf' ou 'pj'.");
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
            System.out.println("Digite seu CPF (apenas números):");
            String cpf = scanner.nextLine();

            // Remover espaços, pontos e traços
            cpf = cpf.replaceAll("[^0-9]", "");

            if (cpf.length() != 11) {
                System.out.println("CPF deve ter 11 dígitos. Tente novamente.");
            } else {

                cpfValido = true;
                pf.setCpf(cpf);
            }
        }
    }


    public void mostrarDadosCliente() {

        if (clienteCadastrado instanceof PessoaFisica) {

            PessoaFisica pf = (PessoaFisica) clienteCadastrado;

            System.out.println("Nome: " + pf.getName());
            System.out.println("CPF: " + pf.getCpf());
            System.out.println("Nascimento: " + pf.getAge());
            System.out.println("Endereço: " + pf.getAddress());

        } else if (clienteCadastrado instanceof PessoaJuridica) {

            PessoaJuridica pj = (PessoaJuridica) clienteCadastrado;

            System.out.println("Nome: " + pj.getName());
            System.out.println("Telefone: " + pj.getPhone());
            System.out.println("CNPJ: " + pj.getCnpj());
            System.out.println("Razão Social: " + pj.getRazaoSocial());
        }
    }
}