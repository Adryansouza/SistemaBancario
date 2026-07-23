package service;

import model.Cliente;
import model.PessoaFisica;
import model.PessoaJuridica;
import repository.ClienteRepository;

import java.sql.SQLException;

// Esta classe cuida das acoes do sistema relacionadas ao cliente, como buscar e mostrar dados.
public class ClienteService {

  
    private final ClienteRepository clienteRepository = new ClienteRepository();

    public Cliente procurarCliente(String documentoUsuario) {


        String documentoLimpo =
                documentoUsuario.replaceAll("[^0-9]", "");

        if (documentoLimpo.isBlank()) {
            System.out.println("Digite um CPF/CNPJ válido.");
            return null;
        }

        try {
            Cliente clienteEncontrado =
                    clienteRepository.buscarCliente(documentoLimpo);

            if (clienteEncontrado == null) {
                System.out.println(
                        "CPF/CNPJ não cadastrado no banco."
                );
            }

            return clienteEncontrado;

        } catch (SQLException e) {
            System.out.println(
                    "Erro ao buscar cliente no banco de dados."
            );

            System.out.println(
                    "Detalhes do erro: " + e.getMessage()
            );

            return null;
        }
    }

   
   

    public void mostrarDadosCliente(Cliente cliente) {
        if (cliente == null || cliente.getDocumento() == null) {
            System.out.println("Cliente invalido.");
            return;
        }

        try {
            Cliente clienteDoBanco = clienteRepository.buscarCliente(cliente.getDocumento());

            if (clienteDoBanco == null) {
                System.out.println("Cliente nao encontrado no banco de dados.");
                return;
            }

            if (clienteDoBanco instanceof PessoaFisica) {
                PessoaFisica pf = (PessoaFisica) clienteDoBanco;

                System.out.println("Nome: " + pf.getNome());
                System.out.println("CPF: " + pf.getCpf());
                System.out.println("Telefone: " + pf.getTelefone());
                System.out.println("Endereco: " + pf.getEndereco());

            } else if (clienteDoBanco instanceof PessoaJuridica) {
                PessoaJuridica pj = (PessoaJuridica) clienteDoBanco;

                System.out.println("Nome: " + pj.getNome());
                System.out.println("Telefone: " + pj.getTelefone());
                System.out.println("CNPJ: " + pj.getCnpj());
                System.out.println("Endereco: " + pj.getEndereco());
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar dados do cliente no banco de dados.");
            System.out.println("Detalhes do erro: " + e.getMessage());
        }
    }
}
