package persistence;

import java.sql.Connection;

// Esta classe serve apenas para testar se a conexao com o MySQL esta funcionando.
public class TesteConexao {


    public static void main(String[] args) {

        try {
            Connection conectar = ConnectionUtil.conectar();
            System.out.println("✅ Conectado com sucesso ao MySQL!");
            conectar.close();
        } catch (Exception e) {
            System.out.println("❌ Erro ao conectar:");
            e.printStackTrace();
        }

    }

}
