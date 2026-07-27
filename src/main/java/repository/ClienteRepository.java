package repository;

import model.Cliente;
import model.PessoaFisica;
import model.PessoaJuridica;
import persistence.ConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

// Esta classe conversa diretamente com o MySQL para salvar, buscar, atualizar e deletar clientes.
public class ClienteRepository {

        public void adicionarCliente(Cliente cliente) throws SQLException {

                String sql = """
                                INSERT INTO cliente
                                (tipo_cliente, nome, documento, telefone, endereco, senha)
                                VALUES (?, ?, ?, ?, ?, ?)
                                """;

                try (
                                Connection connection = ConnectionUtil.conectar();
                                PreparedStatement statement = connection.prepareStatement(sql)) {

                        statement.setString(1, cliente.getTipoCliente());
                        statement.setString(2, cliente.getNome());
                        statement.setString(3, cliente.getDocumento());
                        statement.setString(4, cliente.getTelefone());
                        statement.setString(5, cliente.getEndereco());
                        statement.setString(6, cliente.getSenha());

                        statement.executeUpdate();
                }
        }

        public Cliente buscarCliente(String documento) throws SQLException {

                String sql = """
                                SELECT id, tipo_cliente, nome, documento, telefone, endereco, senha
                                FROM cliente
                                WHERE documento = ?
                                """;

                try (
                                Connection connection = ConnectionUtil.conectar();
                                PreparedStatement statement = connection.prepareStatement(sql)) {

                        statement.setString(1, documento);

                        try (ResultSet resultSet = statement.executeQuery()) {

                                if (resultSet.next()) {

                                        String tipoCliente = resultSet.getString("tipo_cliente");

                                        Cliente clienteEncontrado;

                                        if ("FISICA".equalsIgnoreCase(tipoCliente)) {

                                                PessoaFisica pessoaFisica = new PessoaFisica();

                                                pessoaFisica.setCpf(
                                                                resultSet.getString("documento"));

                                                clienteEncontrado = pessoaFisica;

                                        } else if ("JURIDICA".equalsIgnoreCase(tipoCliente)) {

                                                PessoaJuridica pessoaJuridica = new PessoaJuridica();

                                                pessoaJuridica.setCnpj(
                                                                resultSet.getString("documento"));

                                                clienteEncontrado = pessoaJuridica;

                                        }

                                        else {

                                                throw new SQLException(
                                                                "Tipo de cliente inválido: "
                                                                                + tipoCliente);
                                        }

                                        clienteEncontrado.setNome(
                                                        resultSet.getString("nome"));

                                        clienteEncontrado.setDocumento(
                                                        resultSet.getString("documento"));

                                        clienteEncontrado.setTelefone(
                                                        resultSet.getString("telefone"));

                                        clienteEncontrado.setEndereco(
                                                        resultSet.getString("endereco"));

                                        clienteEncontrado.setSenha(
                                                        resultSet.getString("senha"));

                                        return clienteEncontrado;
                                }
                        }
                }

                return null;
        }

        public void atualizarCliente(Cliente cliente) throws SQLException {
                String sql = """
                                UPDATE cliente
                                SET nome = ?, telefone = ?, endereco = ?
                                WHERE documento = ?
                                """;

                try (Connection connection = ConnectionUtil.conectar();
                                PreparedStatement statement = connection.prepareStatement(sql);) {
                        statement.setString(1, cliente.getNome());
                        statement.setString(2, cliente.getTelefone());
                        statement.setString(3, cliente.getEndereco());
                        statement.setString(4, cliente.getDocumento());

                        statement.executeUpdate();
                } catch (Exception e) {
                        System.out.println("Erro ao atualizar cliente no banco de dados.");
                        System.out.println("Detalhes do erro: " + e.getMessage());
                }
        }

        public void deletarCliente() {

        }
}
