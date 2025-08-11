import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CardDAO {

    public void save(Card card) {
        String sql = "INSERT INTO cards (title, description, column_id) VALUES (?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            preparedStatement.setString(1, card.getTitle());
            preparedStatement.setString(2, card.getDescription());
            preparedStatement.setInt(3, card.getColumnId());
            preparedStatement.executeUpdate();

            try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    card.setId(generatedKeys.getInt(1));
                }
            }
            
            System.out.println("Card '" + card.getTitle() + "' salvo com sucesso!");
            
        } catch (SQLException e) {
            System.err.println("Erro ao salvar o card: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public List<Card> findByColumnId(int columnId) {
        List<Card> cards = new ArrayList<>();
        String sql = "SELECT id, title, description, creation_date, is_blocked, reason_for_blocking FROM cards WHERE column_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setInt(1, columnId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    int id = resultSet.getInt("id");
                    String title = resultSet.getString("title");
                    String description = resultSet.getString("description");
                    LocalDateTime creationDate = resultSet.getTimestamp("creation_date").toLocalDateTime();
                    boolean isBlocked = resultSet.getBoolean("is_blocked");
                    String reasonForBlocking = resultSet.getString("reason_for_blocking");
                    cards.add(new Card(id, title, description, creationDate, isBlocked, reasonForBlocking, columnId));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar cards: " + e.getMessage());
            e.printStackTrace();
        }
        return cards;
    }

    public void delete(int cardId) {
        String sql = "DELETE FROM cards WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, cardId);
            preparedStatement.executeUpdate();
            System.out.println("Card com ID " + cardId + " excluído com sucesso.");
        } catch (SQLException e) {
            System.err.println("Erro ao excluir card: " + e.getMessage());
            e.printStackTrace();
        }
    }
}