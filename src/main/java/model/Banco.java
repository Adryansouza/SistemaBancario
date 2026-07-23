package model;

import persistence.Database;

import java.sql.SQLException;

public class Banco {

    /*
     * Banco precisa possuir um Database para conversar
     * com o banco de dados MySQL.
     */
    private final Database database = new Database();

    public Cliente procurarCliente(String documentoUsuario) {

        /*
         * Remove pontos, traços, barras e espaços.
         *
         * Exemplo:
         * 123.456.789-00
         *
         * vira:
         * 12345678900
         */
        String documentoLimpo =
                documentoUsuario.replaceAll("[^0-9]", "");

        if (documentoLimpo.isBlank()) {
            System.out.println("Digite um CPF/CNPJ válido.");
            return null;
        }

        try {
            Cliente clienteEncontrado =
                    database.buscarCliente(documentoLimpo);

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

    /*
     * Este método é opcional.
     * Ele serve apenas para exibir um cliente já encontrado.
     */
    public void mostrarCliente(Cliente cliente) {

        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        System.out.println("-----------------------------");
        System.out.println("Dados do cliente");
        System.out.println("-----------------------------");
        System.out.println("Tipo: " + cliente.getTipoCliente());
        System.out.println("Nome: " + cliente.getNome());
        System.out.println("Documento: " + cliente.getDocumento());
        System.out.println("Telefone: " + cliente.getTelefone());
        System.out.println("Endereço: " + cliente.getEndereco());
    }
}