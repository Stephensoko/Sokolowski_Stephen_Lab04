import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in); // Create Scanner object

        double price;
        double taxRate = 0.05; // 5% sales tax
        double salesTax;
        double totalCost;

        System.out.print("Enter the price of the purchase: ");
        if (in.hasNextDouble()) {
            price = in.nextDouble();
            in.nextLine(); // clear buffer

            salesTax = price * taxRate;
            totalCost = price + salesTax;

            System.out.println("Purchase price: $" + price);
            System.out.println("Sales tax (5%): $" + salesTax);
            System.out.println("Total cost: $" + totalCost);
        } else {
            String trash = in.nextLine();
            System.out.println("Invalid input: " + trash);
        }

        in.close(); // close Scanner
    }
}
