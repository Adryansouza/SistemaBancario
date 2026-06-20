import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PessoaFisica extends Cliente{



    Scanner scanner = new Scanner(System.in);
    List<String> ClientesPf = new ArrayList<>();

    private String cpf;
    private String age;
    private String address;


    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf){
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

    public void CadastroPF() {

        System.out.println("Digite seu nome: ");
        setName(scanner.nextLine());

        System.out.println("Digite sua data de nascimento: ");
        setAge(scanner.nextLine());

        System.out.println("Digite seu endereço: ");
        setAddress(scanner.nextLine());
    }


}


