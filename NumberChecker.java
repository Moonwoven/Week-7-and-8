import java.util.Scanner;

class NumberChecker {

    // Method to check number type
    public int checkNumber(int number) {
        if (number > 0) {
            return 1;
        } else if (number < 0) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // User input
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Object creation
        NumberChecker checker = new NumberChecker();

        // Method call
        int result = checker.checkNumber(number);

        // Output
        if (result == 1) {
            System.out.println("The number is Positive");
        } else if (result == -1) {
            System.out.println("The number is Negative");
        } else {
            System.out.println("The number is Zero");
        }
    }
}