public class Task3 {
    public static void main(String[] args) {

        double balance = 5000.00;
        double interestRate = 0.17; // 17% per month

        // Interest and balance after first month
        double firstMonthInterest = balance * interestRate;
        double firstMonthBalance = balance + firstMonthInterest;

        // Interest and balance after second month
        double secondMonthInterest = firstMonthBalance * interestRate;
        double secondMonthBalance = firstMonthBalance + secondMonthInterest;

        // Output
        System.out.println("Initial balance: $" + balance);
        System.out.println("Interest after 1 month: $" + firstMonthInterest);
        System.out.println("Balance after 1 month: $" + firstMonthBalance);
        System.out.println("Interest after 2 months: $" + secondMonthInterest);
        System.out.println("Balance after 2 months: $" + secondMonthBalance);
    }
}
