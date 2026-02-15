import java.util.*;

public class Library {
    public static void main(String[] args) {
        LibraryService service = new LibraryService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Find Book");
            System.out.println("4. List All Books");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    service.addBook(new Book(id, title, author));
                    System.out.println("Book added!");
                }

                case 2 -> {
                    System.out.print("Enter ID to remove: ");
                    int removeId = sc.nextInt();
                    service.removeBook(removeId);
                    System.out.println("Book removed!");
                }

                case 3 -> {
                    System.out.print("Enter ID to find: ");
                    int findId = sc.nextInt();
                    Book book = service.findBook(findId);
                    System.out.println(book != null ? book : "Book not found!");
                }

                case 4 -> {
                    System.out.println("Books in Library:");
                    for (Book b : service.getAllBooks()) {
                        System.out.println(b);
                    }
                }

                case 5 -> {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
