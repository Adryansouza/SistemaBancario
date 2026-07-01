import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Banco {

    private List<Cliente> clientes = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    public void adicionarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public void listarClientes() {
        for (Cliente cliente : clientes) {
            System.out.println(cliente.getName());
        }
    }

    public static Cliente procurarCliente(String CpfUsuario){

        Cliente.getCpf();
        if (getCpf == CpfUsuario) {
            
            System.out.println(Cliente.get);

        }
        




    }
}