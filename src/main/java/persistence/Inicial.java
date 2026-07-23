package persistence;

import org.flywaydb.core.Flyway;

public class Inicial {
    public static void main(String[] args) {
        Flyway flyway = Flyway.configure()
                .dataSource("jdbc:mysql://localhost:3306/database_banco", "root", "A250124b*")
                .load();

        flyway.migrate();
    }
}