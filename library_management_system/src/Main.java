import Books.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        // Create user list
        List<User> users = new ArrayList<>();
        users.add(new admin(101, "admin123"));
        users.add(new Student(201, "stud123"));

        System.out.println("Welcome to Library Management System");
        System.out.print("Enter User ID: ");
        int uid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Password: ");
        String pwd = sc.nextLine();

        User loggedInUser = null;
        for (User u : users) {
            if (u.login(uid, pwd)) {
                loggedInUser = u;
                break;
            }
        }

        if (loggedInUser == null) {
            System.out.println("Invalid credentials.");
            return;
        }

        String role = loggedInUser.getrole();
        System.out.println("Login successful as " + role);

        boolean running = true;
        while (running) {
            if (role.equals("admin")) {
                System.out.println("\nAdmin Menu:");
                System.out.println("1. Add Book");
                System.out.println("2. View All Books");
                System.out.println("3. Search Book by Title");
                System.out.println("4. Logout");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Book Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();
                        Books book = new Books(id, title, author);
                        library.addBook(book);
                        System.out.println("Book added successfully.");
                        break;

                    case 2:
                        System.out.println("\nAll Books:");
                        for (Books b : library.getBooks()) {
                            System.out.println(b);
                        }
                        break;

                    case 3:
                        System.out.print("Enter Title to Search: ");
                        String searchTitle = sc.nextLine();
                        Books found = library.findBookByTitle(searchTitle);
                        if (found != null) {
                            System.out.println("Found: " + found);
                        } else {
                            System.out.println("Book not found.");
                        }
                        break;

                    case 4:
                        running = false;
                        System.out.println("Logged out.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } else if (role.equals("Student")) {
                System.out.println("\nStudent Menu:");
                System.out.println("1. View All Books");
                System.out.println("2. Search Book by Title");
                System.out.println("3. Logout");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.println("\nAll Books:");
                        for (Books b : library.getBooks()) {
                            System.out.println(b);
                        }
                        break;

                    case 2:
                        System.out.print("Enter Title to Search: ");
                        String searchTitle = sc.nextLine();
                        Books found = library.findBookByTitle(searchTitle);
                        if (found != null) {
                            System.out.println("Found: " + found);
                        } else {
                            System.out.println("Book not found.");
                        }
                        break;

                    case 3:
                        running = false;
                        System.out.println("Logged out.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            }
        }

        sc.close();
    }
}
