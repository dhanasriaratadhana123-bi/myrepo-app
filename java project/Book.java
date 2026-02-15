import java.io.Serializable;

public class Book implements Serializable {
    private final int id;
    private final String title;
    private  final String author;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }

    @Override
    public String toString() {
        return id + "," + title + "," + author;
    }

    public static Book fromString(String line) {
        String[] parts = line.split(",");
        return new Book(Integer.parseInt(parts[0]), parts[1], parts[2]);
    }
    public static void main(String[] args) {
        
    }
}
