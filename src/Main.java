public class Main {
    public static void main(String[] args) {

        // ----- INT VARIABLES -----
        int intOperandA = 1;
        int intOperandB = 5;
        int intSum, intProduct, intDifference, intQuotient, intModulo;

        // Arithmetic with int
        intSum = intOperandA + intOperandB;
        System.out.println("The sum using ints of " + intOperandA + " + " + intOperandB + " is " + intSum);

        intDifference = intOperandA - intOperandB;
        System.out.println("The difference using ints of " + intOperandA + " - " + intOperandB + " is " + intDifference);

        intProduct = intOperandA * intOperandB;
        System.out.println("The product using ints of " + intOperandA + " * " + intOperandB + " is " + intProduct);

        intQuotient = intOperandB / intOperandA; // int division
        System.out.println("The quotient using ints of " + intOperandB + " / " + intOperandA + " is " + intQuotient);

        intModulo = intOperandB % intOperandA;
        System.out.println("The modulo using ints of " + intOperandB + " % " + intOperandA + " is " + intModulo);

        // ----- DOUBLE VARIABLES -----
        double doubleOperandA = 3.5;
        double doubleOperandB = 2.0;
        double doubleSum, doubleProduct, doubleDifference, doubleQuotient;

        // Arithmetic with double
        doubleSum = doubleOperandA + doubleOperandB;
        System.out.println("The sum using doubles of " + doubleOperandA + " + " + doubleOperandB + " is " + doubleSum);

        doubleDifference = doubleOperandA - doubleOperandB;
        System.out.println("The difference using doubles of " + doubleOperandA + " - " + doubleOperandB + " is " + doubleDifference);

        doubleProduct = doubleOperandA * doubleOperandB;
        System.out.println("The product using doubles of " + doubleOperandA + " * " + doubleOperandB + " is " + doubleProduct);

        doubleQuotient = doubleOperandA / doubleOperandB;
        System.out.println("The quotient using doubles of " + doubleOperandA + " / " + doubleOperandB + " is " + doubleQuotient);

        // ----- ADDITIONAL VARIABLES -----
        double myLunchCost = 12.50;
        int numberOfKids = 3;
        boolean isRaining = false;
        double gasPrice = 4.20;
        int favoriteNumber = 7;
        double shoeSize = 10.5;
        int birthMonth = 11;
        String fullName = "Stephen Sokolowski";

        System.out.println("The cost of my lunch is: " + myLunchCost);
        System.out.println("The number of kids in my family is: " + numberOfKids);
        System.out.println("Is it raining? " + isRaining);
        System.out.println("The price of a gallon of gas is: " + gasPrice);
        System.out.println("My favorite number is: " + favoriteNumber);
        System.out.println("My shoe size is: " + shoeSize);
        System.out.println("My birth month is: " + birthMonth);
        System.out.println("My full name is: " + fullName);
    }
}
