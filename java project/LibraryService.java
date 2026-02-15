import java.io.IOException;
import java.util.*;

public class LibraryService {
    private List<Book> books;

    public LibraryService() {
        try {
            books = FileUtil.loadBooks();
        } catch (IOException e) {
            books = new ArrayList<>();
        }
    }

    public void addBook(Book book) {
        books.add(book);
        save();
    }

    public void removeBook(int id) {
        books.removeIf(b -> b.getId() == id);
        save();
    }

    public Book findBook(int id) {
        return books.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }

    public List<Book> getAllBooks() {
        return books;
    }

    private void save() {
        try {
            FileUtil.saveBooks(books);
        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }
}

