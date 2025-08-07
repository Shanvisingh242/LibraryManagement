import java.util.Scanner;

public class Mainn
{
     public static void main(String[] args) {
            library lib = new library();
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n====== Library Menu ======");
                System.out.println("1. Add Book");
                System.out.println("2. Register User");
                System.out.println("3. View Books");
                System.out.println("4. Issue Book");
                System.out.println("5. Return Book");
                System.out.println("6. Exit");
                System.out.print("Choose option: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter book id: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter author: ");
                        String author = sc.nextLine();
                        lib.addBook(new Book(id, title, author));
                        break;
                    case 2:
                        System.out.print("Enter user id: ");
                        int userId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();
                        lib.registerUser(new User(userId, name));
                        break;
                    case 3:
                        lib.displayBooks();
                        break;
                    case 4:
                        System.out.print("Enter book id to issue: ");
                        int issueId = sc.nextInt();
                        lib.issueBook(issueId);
                        break;
                    case 5:
                        System.out.print("Enter book id to return: ");
                        int returnId = sc.nextInt();
                        lib.ReturnBook(returnId);
                        break;
                    case 6:
                        System.out.println("Exiting... Thank you!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid option!");
                }
            }
        }
    }