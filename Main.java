package DemoProject;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CustomerService cs = new CustomerService();
        BookingService bs = new BookingService();

        while (true) {
            System.out.println("\n==== CAB MANAGEMENT SYSTEM ====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    cs.registerCustomer();
                    break;

                case 2:
                    int id = cs.loginCustomer();
                    if (id != -1) {
                        while (true) {
                            System.out.println("\n--- Customer Menu ---");
                            System.out.println("1. Book Cab");
                            System.out.println("2. Logout");
                            System.out.print("Choose option: ");
                            int ch = sc.nextInt();
                            sc.nextLine();

                            if (ch == 1)
                                bs.bookCab(id);
                            else if (ch == 2)
                                break;
                        }
                    }
                    break;
                    

                case 3:
                    System.out.println("Goodbye 👋");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
