import java.time.LocalDateTime;

public class Card {
    private int id;
    private String title;
    private String description;
    private LocalDateTime creationDate;
    private boolean isBlocked;
    private String reasonForBlocking;
    private int columnId;

    // Construtor
    public Card(int id, String title, String description, LocalDateTime creationDate, boolean isBlocked, String reasonForBlocking, int columnId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.creationDate = creationDate;
        this.isBlocked = isBlocked;
        this.reasonForBlocking = reasonForBlocking;
        this.columnId = columnId;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public boolean isBlocked() {
        return isBlocked;
    }

    public void setBlocked(boolean blocked) {
        isBlocked = blocked;
    }

    public String getReasonForBlocking() {
        return reasonForBlocking;
    }

    public void setReasonForBlocking(String reasonForBlocking) {
        this.reasonForBlocking = reasonForBlocking;
    }

    public int getColumnId() {
        return columnId;
    }

    public void setColumnId(int columnId) {
        this.columnId = columnId;
    }
}