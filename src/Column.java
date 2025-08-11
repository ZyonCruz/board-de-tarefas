import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ColumnDAO {

    public void save(Column column) {
        String sql = "INSERT INTO columns (name, type, board_id, column_order) VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            preparedStatement.setString(1, column.getName());
            preparedStatement.setString(2, column.getType());
            preparedStatement.setInt(3, column.getBoardId());
            preparedStatement.setInt(4, column.getColumnOrder());
            preparedStatement.executeUpdate();
            
            try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    column.setId(generatedKeys.getInt(1));
                }
            }

            System.out.println("Column '" + column.getName() + "' salva com sucesso!");
            
        } catch (SQLException e) {
            System.err.println("Erro ao salvar a coluna: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public List<Column> findByBoardId(int boardId) {
        List<Column> columns = new ArrayList<>();
        String sql = "SELECT id, name, type, column_order FROM columns WHERE board_id = ? ORDER BY column_order";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setInt(1, boardId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    int id = resultSet.getInt("id");
                    String name = resultSet.getString("name");
                    String type = resultSet.getString("type");
                    int columnOrder = resultSet.getInt("column_order");
                    columns.add(new Column(id, name, type, boardId, columnOrder));
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao buscar colunas: " + e.getMessage());
            e.printStackTrace();
        }
        return columns;
    }

    public void delete(int columnId) {
        String sql = "DELETE FROM columns WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, columnId);
            preparedStatement.executeUpdate();
            System.out.println("Coluna com ID " + columnId + " excluída com sucesso.");
        } catch (SQLException e) {
            System.err.println("Erro ao excluir coluna: " + e.getMessage());
            e.printStackTrace();
        }
    }
}