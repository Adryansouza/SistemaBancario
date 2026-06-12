import java.util.Scanner;

public class CadastroBanco {

    Scanner scanner = new Scanner(System.in);

    private Cliente clienteCadastrado;

    public Cliente getClienteCadastrado() {
        return clienteCadastrado;
    }

    public void Cadastro(){

        System.out.println("Cadastro como pf ou pj ?");
        String opcaoLogin = scanner.next();

        if (opcaoLogin.equals("pf")){
            PessoaFisica pf = new PessoaFisica();
            pf.CadastroPF();
            clienteCadastrado = pf;

        } else if (opcaoLogin.equals("pj")) {
            PessoaJuridica pj = new PessoaJuridica();
            pj.CadastroPj();
            clienteCadastrado = pj;
        }
    }
}