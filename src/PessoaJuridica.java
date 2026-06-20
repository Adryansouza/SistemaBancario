import java.lang.reflect.GenericArrayType;
import java.util.ArrayList;
import java.util.List;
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

        PessoaJuridica ClientePj = new PessoaJuridica();

        System.out.print("Nome: ");
        ClientePj.setName(scanner.nextLine());


        System.out.print("Telefone: ");
        ClientePj.setPhone(scanner.nextLine());

        System.out.print("CNPJ: ");
        ClientePj.setCnpj(scanner.nextLine());

        System.out.print("Razão Social: ");
        ClientePj.setRazaoSocial(scanner.nextLine());



        System.out.println("PJ cadastrada com sucesso!");

    }
}