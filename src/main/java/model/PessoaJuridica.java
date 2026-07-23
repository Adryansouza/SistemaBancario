package model;

import persistence.Database;

import java.util.Scanner;

import static model.Cliente.*;

public class PessoaJuridica extends Cliente {

    Scanner scanner = new Scanner(System.in);

    private String cnpj;
    private String razaoSocial;

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    @Override
    public String getTipoCliente() {
        return "JURIDICA";
    }

    public void CadastroPj() {
        boolean nomeValido = false;

        while (!nomeValido) {
            System.out.print("Nome: ");
            String nomeDigitado = scanner.nextLine();

            if (nomeDigitado.isBlank()) {
                System.out.println("Erro: O nome nao pode ficar em branco! Tente novamente.");
            } else {
                setNome(nomeDigitado);
                nomeValido = true;
            }
        }

        boolean telefoneValido = false;
        while (!telefoneValido) {
            System.out.print("Telefone: ");
            String telefoneDigitado = scanner.nextLine();

            if (telefoneDigitado.isBlank()) {
                System.out.println("Erro: O telefone nao pode ficar em branco! Tente novamente.");
            } else {
                setTelefone(telefoneDigitado);
                telefoneValido = true;
            }
        }

        boolean razaoValida = false;
        while (!razaoValida) {
            System.out.print("Razao Social: ");
            String razaoDigitada = scanner.nextLine();

            if (razaoDigitada.isBlank()) {
                System.out.println("Erro: A razao social nao pode ficar em branco! Tente novamente.");
            } else {
                setRazaoSocial(razaoDigitada);
                razaoValida = true;
            }
        }


    }
}
