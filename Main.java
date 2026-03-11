import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibrarySystem library = new LibrarySystem();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Add Book\n2. Remove Book\n3. Add User\n4. Remove User\n5. Borrow Book\n6. Return Book\n7. Display Books\n8. Display Users\n9. Display Borrow History\n10. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter year: ");
                    int year = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();
                    library.addBook(new Book(title, author, year, isbn));
                    break;
                case 2:
                    System.out.print("Enter ISBN of book to remove: ");
                    String removeIsbn = scanner.nextLine();
                    library.removeBook(removeIsbn);
                    break;
                case 3:
                    System.out.print("Enter first name: ");
                    String firstName = scanner.nextLine();
                    System.out.print("Enter last name: ");
                    String lastName = scanner.nextLine();
                    System.out.print("Enter user ID: ");
                    int userId = scanner.nextInt();
                    scanner.nextLine();
                    library.addUser(new User(firstName, lastName, userId));
                    break;
                case 4:
                    System.out.print("Enter user ID to remove: ");
                    int removeUserId = scanner.nextInt();
                    scanner.nextLine();
                    library.removeUser(removeUserId);
                    break;
                case 5:
                    System.out.print("Enter ISBN to borrow: ");
                    String borrowIsbn = scanner.nextLine();
                    System.out.print("Enter user ID: ");
                    int borrowUserId = scanner.nextInt();
                    scanner.nextLine();
                    library.borrowBook(borrowIsbn, borrowUserId);
                    break;
                case 6:
                    System.out.print("Enter ISBN to return: ");
                    String returnIsbn = scanner.nextLine();
                    library.returnBook(returnIsbn);
                    break;
                case 7:
                    library.displayBooks();
                    break;
                case 8:
                    library.displayUsers();
                    break;
                case 9:
                    library.displayBorrowHistory();
                    break;
                case 10:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
