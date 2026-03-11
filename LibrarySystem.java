import java.util.ArrayList;

public class LibrarySystem {
    private ArrayList<Book> books;
    private ArrayList<User> users;
    private ArrayList<String> borrowHistory;

    public LibrarySystem() {
        books = new ArrayList<>();
        users = new ArrayList<>();
        borrowHistory = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(String isbn) {
        books.removeIf(book -> book.getIsbn().equals(isbn));
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void removeUser(int userId) {
        users.removeIf(user -> user.getUserId() == userId);
    }

    public void borrowBook(String isbn, int userId) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn) && book.isAvailable()) {
                book.setAvailable(false);
                borrowHistory.add("User " + userId + " borrowed " + book.getTitle());
                return;
            }
        }
        System.out.println("Book not available or does not exist.");
    }

    public void returnBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn) && !book.isAvailable()) {
                book.setAvailable(true);
                return;
            }
        }
        System.out.println("Invalid return request.");
    }

    public void displayBooks() {
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void displayUsers() {
        for (User user : users) {
            System.out.println(user);
        }
    }

    public void displayBorrowHistory() {
        for (String entry : borrowHistory) {
            System.out.println(entry);
        }
    }
}
