package model;

import java.util.Scanner;

// Esta classe representa um cliente pessoa fisica, ou seja, uma pessoa com CPF.
public class PessoaFisica extends Cliente {

    Scanner scanner = new Scanner(System.in);

    private String cpf;
    private String age;
    private String address;

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }


    @Override
    public String getTipoCliente() {
        return "FISICA";
    }

    public void CadastroPF() {
        // 1 validar nome
        boolean nomeValido = false;
        while (!nomeValido) {
            System.out.println("Digite seu nome: ");
            String nomeDigitado = scanner.nextLine();

            if (nomeDigitado.isBlank()) {
                System.out.println("Erro: O nome nao pode ficar em branco! Tente novamente.");
            } else {
                setNome(nomeDigitado);
                nomeValido = true;
            }
        }

        // 2 validar data
        boolean dataValida = false;
        while (!dataValida) {
            System.out.println("Digite sua data de nascimento (DD/MM/AAAA): ");
            String dataDigitada = scanner.nextLine();

            if (dataDigitada.isBlank()) {
                System.out.println("Erro: A data nao pode ficar em branco!");
            } else {
                setAge(dataDigitada);
                dataValida = true;
            }
        }

        // 3 validar endereco
        boolean enderecoValido = false;
        while (!enderecoValido) {
            System.out.println("Digite seu endereco: ");
            String enderecoDigitado = scanner.nextLine();

            if (enderecoDigitado.isBlank()) {
                System.out.println("Erro: O endereco nao pode ficar em branco!");
            } else {
                setAddress(enderecoDigitado);
                setEndereco(enderecoDigitado);
                enderecoValido = true;
            }
        }
    }
}
