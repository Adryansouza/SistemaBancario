package persistence;

import model.Cliente;
import model.PessoaFisica;
import model.PessoaJuridica;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Database {


    public void adicionarCliente(Cliente cliente) throws SQLException {

        String sql = """
                INSERT INTO cliente
                (tipo_cliente, nome, documento, telefone, endereco)
                VALUES (?, ?, ?, ?, ?)
                """;


        try (
                Connection connection = ConnectionUtil.conectar();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {


            statement.setString(1, cliente.getTipoCliente());
            statement.setString(2, cliente.getNome());
            statement.setString(3, cliente.getDocumento());
            statement.setString(4, cliente.getTelefone());
            statement.setString(5, cliente.getEndereco());


            statement.executeUpdate();
        }
    }


    public Cliente buscarCliente(String documento) throws SQLException {

        String sql = """
                SELECT id, tipo_cliente, nome, documento, telefone, endereco
                FROM cliente
                WHERE documento = ?
                """;

        try (
                Connection connection = ConnectionUtil.conectar();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {


            statement.setString(1, documento);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {


                    String tipoCliente =
                            resultSet.getString("tipo_cliente");

                    Cliente clienteEncontrado;


                    if ("FISICA".equalsIgnoreCase(tipoCliente)) {

                        PessoaFisica pessoaFisica = new PessoaFisica();


                        pessoaFisica.setCpf(
                                resultSet.getString("documento")
                        );

                        clienteEncontrado = pessoaFisica;

                    } else if ("JURIDICA".equalsIgnoreCase(tipoCliente)) {

                        PessoaJuridica pessoaJuridica =
                                new PessoaJuridica();


                        pessoaJuridica.setCnpj(
                                resultSet.getString("documento")
                        );

                        clienteEncontrado = pessoaJuridica;

                    } else {


                        throw new SQLException(
                                "Tipo de cliente inválido: "
                                        + tipoCliente
                        );
                    }


                    clienteEncontrado.setNome(
                            resultSet.getString("nome")
                    );

                    clienteEncontrado.setDocumento(
                            resultSet.getString("documento")
                    );

                    clienteEncontrado.setTelefone(
                            resultSet.getString("telefone")
                    );

                    clienteEncontrado.setEndereco(
                            resultSet.getString("endereco")
                    );


                    return clienteEncontrado;
                }
            }
        }


        return null;
    }

    public void atualizarCliente() {

    }

    public void deletarCliente() {

    }
}