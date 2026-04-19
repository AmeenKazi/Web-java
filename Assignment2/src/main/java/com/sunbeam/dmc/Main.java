package com.sunbeam.dmc;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookDao bookDao = new BookDao();
        int choice;

        do {
            System.out.println("\n********** BOOKSHOP MENU **********");
            System.out.println("1. Add New Book (Save)");
            System.out.println("2. Display All Books");
            System.out.println("3. Find Book by ID");
            System.out.println("4. Search by Name (Like)");
            System.out.println("5. Search by Author");
            System.out.println("6. Search by Subject");
            System.out.println("7. Search by Price Range");
            System.out.println("8. Update Book Details");
            System.out.println("9. Delete Book by ID");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.println("Enter ID, Name, Author, Subject, Price:");
                        int id = sc.nextInt(); sc.nextLine();
                        String name = sc.nextLine();
                        String author = sc.nextLine();
                        String subject = sc.nextLine();
                        double price = sc.nextDouble();
                        bookDao.save(new Book(id, name, author, subject, price));
                        System.out.println("Book Added!");
                        break;

                    case 2: 
                        bookDao.findAll().forEach(System.out::println);
                        break;

                    case 3: 
                        System.out.print("Enter Book ID: ");
                        Book b = bookDao.findById(sc.nextInt());
                        System.out.println(b != null ? b : "Not Found!");
                        break;

                    case 4: 
                        System.out.print("Enter name keyword: ");
                        sc.nextLine();
                        bookDao.findByNameLike(sc.nextLine()).forEach(System.out::println);
                        break;

                    case 5: 
                        System.out.print("Enter Author name: ");
                        sc.nextLine();
                        bookDao.findByAuthor(sc.nextLine()).forEach(System.out::println);
                        break;

                    case 6: 
                        System.out.print("Enter Subject: ");
                        sc.nextLine();
                        bookDao.findBySubject(sc.nextLine()).forEach(System.out::println);
                        break;

                    case 7: 
                        System.out.print("Enter Min and Max Price: ");
                        double min = sc.nextDouble();
                        double max = sc.nextDouble();
                        bookDao.findByPriceBetween(min, max).forEach(System.out::println);
                        break;

                    case 8: 
                        System.out.print("Enter existing ID to update: ");
                        int upId = sc.nextInt(); sc.nextLine();
                        System.out.println("Enter New Name, Author, Subject, Price:");
                        bookDao.update(new Book(upId, sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextDouble()));
                        System.out.println("Book Updated!");
                        break;

                    case 9: 
                        System.out.print("Enter ID to delete: ");
                        int delId = sc.nextInt();
                        int rows = bookDao.deleteById(delId);
                        System.out.println(rows > 0 ? "Deleted Successfully!" : "ID not found!");
                        break;

                    case 0:
                        System.out.println("Exit!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        } while (choice != 0);
        sc.close();
    }
}
