import java.util.Scanner;

class HandshakeCalculator {

    // Method to calculate handshakes
    public int calculateHandshakes(int numberOfStudents) {
        return (numberOfStudents * (numberOfStudents - 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // User input
        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        // Object creation
        HandshakeCalculator calculator = new HandshakeCalculator();

        // Method call
        int totalHandshakes = calculator.calculateHandshakes(numberOfStudents);

        // Output
        System.out.println("Maximum number of handshakes: " + totalHandshakes);
    }
}