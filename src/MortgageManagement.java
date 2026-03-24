import java.util.ArrayList;
import java.util.Scanner;

public class MortgageManagement {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<House> houses = new ArrayList<>();

        int choice = 0;

        while (choice != 5) {
            System.out.println("\nReal Estate Listings Management System");
            System.out.println("1. Add Property with Address and Price");
            System.out.println("2. Add Property with Full Details");
            System.out.println("3. Display All Houses");
            System.out.println("4. Update House Details (except Address)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter address: ");
                    String address = scanner.nextLine();

                    System.out.print("Enter price: ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();

                    House house1 = new House(address, price);
                    houses.add(house1);

                    System.out.println("House added.");
                    break;

                case 2:
                    System.out.print("Enter address: ");
                    String address2 = scanner.nextLine();

                    System.out.print("Enter price: ");
                    double price2 = scanner.nextDouble();

                    System.out.print("Enter down payment: ");
                    double downPayment = scanner.nextDouble();

                    System.out.print("Enter mortgage rate: ");
                    double mortgageRate = scanner.nextDouble();
                    scanner.nextLine();

                    House house2 = new House(address2, price2, downPayment, mortgageRate);
                    houses.add(house2);

                    System.out.println("House added.");
                    break;

                case 3:
                    if (houses.isEmpty()) {
                        System.out.println("No houses to display.");
                    } else {
                        for (House h : houses) {
                            h.printHouseDetails();
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter address to update: ");
                    String search = scanner.nextLine();

                    boolean found = false;

                    for (House h : houses) {
                        if (h.getAddress().equalsIgnoreCase(search)) {

                            System.out.print("New price: ");
                            h.setPrice(scanner.nextDouble());

                            System.out.print("New down payment: ");
                            h.setDownPayment(scanner.nextDouble());

                            System.out.print("New mortgage rate: ");
                            h.setMortgageRate(scanner.nextDouble());
                            scanner.nextLine();

                            System.out.println("House updated.");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("House not found.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting program.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}