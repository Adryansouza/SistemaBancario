package repository;

import persistence.ConnectionUtil;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransacaoRepository {

    public void registrarTransacao(Long contaId,String tipo,BigDecimal valor,String descricao) throws SQLException {

        String sql = """
                INSERT INTO transacoes
                (conta_id, tipo, valor, descricao)
                VALUES (?, ?, ?, ?)
                """;

        try (
                Connection connection = ConnectionUtil.conectar();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setLong(1, contaId);
            statement.setString(2, tipo);
            statement.setBigDecimal(3, valor);
            statement.setString(4, descricao);

            statement.executeUpdate();
        }
    }
}