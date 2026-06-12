import java.util.Scanner;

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

    public void CadastroPj() {

        System.out.print("Nome: ");
        setName(scanner.nextLine());

        System.out.print("Telefone: ");
        setPhone(scanner.nextLine());

        System.out.print("CNPJ: ");
        setCnpj(scanner.nextLine());

        System.out.print("Razão Social: ");
        setRazaoSocial(scanner.nextLine());

        System.out.println("PJ cadastrada com sucesso!");

    }
}