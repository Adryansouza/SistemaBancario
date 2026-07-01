import java.util.ArrayList;
import java.util.List;

public class Banco {

    private List<Cliente> clientes = new ArrayList<>();

    public void adicionarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public void listarClientes() {
        for (Cliente cliente : clientes) {
            System.out.println(cliente.getName());
        }
    }

    public Cliente procurarCliente(String documentoUsuario) {
        for (Cliente cliente : clientes) {
            if (cliente instanceof PessoaFisica) {
                PessoaFisica pf = (PessoaFisica) cliente;

                if (documentoUsuario.equals(pf.getCpf())) {
                    return cliente;
                }
            } else if (cliente instanceof PessoaJuridica) {
                PessoaJuridica pj = (PessoaJuridica) cliente;

                if (documentoUsuario.equals(pj.getCnpj())) {
                    return cliente;
                }
            }
        }

        System.out.println("CPF/CNPJ invalido ou Conta nao cadastrada");
        return null;
    }
}
