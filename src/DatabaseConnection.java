import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/board_de_tarefas";
    private static final String USER = "root";
    private static final String PASSWORD = "SUA_SENHA"; // <-- Substitua pela sua senha do MySQL!

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}