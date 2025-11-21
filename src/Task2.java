public class Task2 {
    public static void main(String[] args) {

        // Seasonal maintenance costs
        double springCost = 250.00;
        double summerCost = 180.00;
        double fallCost = 220.00;
        double winterCost = 300.00;

        // Total yearly maintenance
        double totalYearlyCost = springCost + summerCost + fallCost + winterCost;

        // Output each seasonal cost and the total
        System.out.println("Spring maintenance cost: $" + springCost);
        System.out.println("Summer maintenance cost: $" + summerCost);
        System.out.println("Fall maintenance cost: $" + fallCost);
        System.out.println("Winter maintenance cost: $" + winterCost);
        System.out.println("Total yearly maintenance cost: $" + totalYearlyCost);
    }
}

