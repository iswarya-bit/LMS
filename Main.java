import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM=====");

            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int bookId = scanner.nextInt();

                    scanner.nextLine();

                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();

                    Book newBook = new Book(
                            bookId,
                            title,
                            author);

                    library.addBook(newBook);

                    break;
                case 2:
                    System.out.println("\n===== BOOKS IN LIBRARY =====");
                    library.displayBooks();
                    break;
                case 3:
                    System.out.print("Enter Book ID to search: ");
                    int searchId = scanner.nextInt();
                    Book foundBook = library.searchBookById(searchId);
                    if (foundBook != null) {
                        System.out.println("ID      : " + foundBook.getBookId());
                        System.out.println("Title   : " + foundBook.getTitle());
                        System.out.println("Author  : " + foundBook.getAuthor());
                        System.out.println("Status  : "
                                + (foundBook.isIssued()
                                        ? "Issued"
                                        : "Available"));
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = scanner.nextInt();
                    library.issueBook(issueId);
                    break;
                case 5:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = scanner.nextInt();
                    library.returnBook(returnId);
                    break;
                case 6:
                    System.out.println("Thank You For Using Library Management System");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}