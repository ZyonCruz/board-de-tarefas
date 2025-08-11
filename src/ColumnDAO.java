import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ColumnDAO {
    
    // Método para salvar uma Column no banco de dados
    public void save(Column column) {
        String sql = "INSERT INTO columns (name, type, board_id, column_order) VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setString(1, column.getName());
            preparedStatement.setString(2, column.getType());
            preparedStatement.setInt(3, column.getBoardId());
            preparedStatement.setInt(4, column.getColumnOrder());
            preparedStatement.executeUpdate();
            
            System.out.println("Column '" + column.getName() + "' salva com sucesso!");
            
        } catch (SQLException e) {
            System.err.println("Erro ao salvar a coluna: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // Outros métodos para encontrar, atualizar e excluir Columns podem ser adicionados aqui
}