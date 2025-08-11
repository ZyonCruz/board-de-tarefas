import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BoardDAO {

    public void save(Board board) {
        String sql = "INSERT INTO boards (name) VALUES (?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            preparedStatement.setString(1, board.getName());
            preparedStatement.executeUpdate();

            try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    board.setId(generatedKeys.getInt(1));
                }
            }

            System.out.println("Board '" + board.getName() + "' salvo com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao salvar o board: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public List<Board> findAll() {
        List<Board> boards = new ArrayList<>();
        String sql = "SELECT id, name FROM boards";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                Board board = new Board(id, name);
                boards.add(board);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar os boards: " + e.getMessage());
            e.printStackTrace();
        }

        return boards;
    }

    public void delete(int boardId) {
        String sql = "DELETE FROM boards WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, boardId);
            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Board com ID " + boardId + " excluído com sucesso!");
            } else {
                System.out.println("Nenhum board encontrado com o ID " + boardId + ".");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao excluir o board: " + e.getMessage());
            e.printStackTrace();
        }
    }
}