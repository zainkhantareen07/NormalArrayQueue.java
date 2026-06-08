import java.util.Scanner;
import java.util.ArrayList;

class Customer {
    private int id;
    private String name;
    private double units;
    private double billAmount;

    // Constructor
    public Customer(int id, String name, double units) {
        this.id = id;
        this.name = name;
        this.units = units;
        this.billAmount = calculateBill(units);
    }

    // Method to calculate bill based on slab rates
    private double calculateBill(double units) {
        double amount = 0;
        if (units <= 100) {
            amount = units * 5;        // Rs 5 per unit for first 100 units
        } else if (units <= 200) {
            amount = 100 * 5 + (units - 100) * 7;  // next 100 units @ 7/unit
        } else {
            amount = 100 * 5 + 100 * 7 + (units - 200) * 10; // >200 units @10/unit
        }
        return amount;
    }

    public void displayBill() {
        System.out.println("\n--- Customer Electricity Bill ---");
        System.out.println("Customer ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Units Consumed: " + units);
        System.out.println("Total Bill: Rs " + billAmount);
        System.out.println("-------------------------------");
    }
}

public class ElectricityBillingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Customer> customers = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n--- Electricity Billing System ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Display All Bills");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Units Consumed: ");
                    double units = sc.nextDouble();
                    Customer c = new Customer(id, name, units);
                    customers.add(c);
                    System.out.println("Customer added successfully!");
                    break;

                case 2:
                    if (customers.isEmpty()) {
                        System.out.println("No customers found!");
                    } else {
                        for (Customer cust : customers) {
                            cust.displayBill();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 3);

        sc.close();
    }
}

