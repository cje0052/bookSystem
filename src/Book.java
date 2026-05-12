import java.util.UUID;

public class Book {
    UUID id;
    String title;
    String author;
    boolean available;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Book(UUID id, String author, boolean available, String title) {
        this.author = author;
        this.available = available;
        this.id = id;
        this.title = title;
    }
}
