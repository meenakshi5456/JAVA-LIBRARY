import java.util.*;

class Book {
    String title;
    String author;
    boolean isIssued;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isIssued = false; 
}
}


class User {
    String name;
    int userId;

    User(String name, int userId) {
        this.name = name;
        this.userId = userId;
    }
}


class Library {
    ArrayList<Book> books = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();

    
    void addBook(String title, String author) {
        books.add(new Book(title, author));
        System.out.println("Book added ");
    }

    
    void addUser(String name, int userId) {
        users.add(new User(name, userId));
        System.out.println(" User added");
    }

    
    void showBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        System.out.println("\nAvailable Books:");
        for (Book b : books) {
            System.out.println(" " + b.title + " by " + b.author + (b.isIssued ? " (Issued)" : " (Available)"));
        }
    }

    
    void issueBook(String title) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title) && !b.isIssued) {
                b.isIssued = true;
                System.out.println("Book issued successfully!");
                return;
            }
        }
        System.out.println("Book not available or already issued.");
    }

    
    void returnBook(String title) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title) && b.isIssued) {
                b.isIssued = false;
                System.out.println(" Book returned successfully!");
                return;
            }
        }
        System.out.println("Book not found or not issued.");
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add User");
            System.out.println("3. Show Books");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Book Author: ");
                    String author = sc.nextLine();
                    library.addBook(title, author);
                    break;

                case 2:
                    System.out.print("Enter User Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter User ID: ");
                    int id = sc.nextInt();
                    library.addUser(name, id);
                    break;

                case 3:
                    library.showBooks();
                    break;

                case 4:
                    System.out.print("Enter Book Title to Issue: ");
                    String issueTitle = sc.nextLine();
                    library.issueBook(issueTitle);
                    break;

                case 5:
                    System.out.print("Enter Book Title to Return: ");
                    String returnTitle = sc.nextLine();
                    library.returnBook(returnTitle);
                    break;

                case 6:
                    System.out.println(" Exit");
                    sc.close();
                    return;

                default:
                    System.out.println(" TRY AGAIN");
            }
        }
    }
}
