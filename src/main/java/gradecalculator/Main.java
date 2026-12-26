
package gradecalculator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double passingMark = 40;

        System.out.println("STUDENT GRADE CALCULATOR");
        System.out.println("------------------------");

        int numberOfMarks;

        while (true) {
            System.out.print("How many marks (1-20)? ");

            if (scanner.hasNextInt()) {
                numberOfMarks = scanner.nextInt();

                if (numberOfMarks >= 1 && numberOfMarks <= 20) {
                    break;
                }
            } else {
                scanner.next();
            }

            System.out.println("Please enter a whole number from 1 to 20.");
        }

        double[] marks = new double[numberOfMarks];

        for (int i = 0; i < marks.length; i++) {

            while (true) {
                System.out.print("Enter mark " + (i + 1) + " (0-100): ");

                if (scanner.hasNextDouble()) {
                    double mark = scanner.nextDouble();

                    if (Double.isFinite(mark) && mark >= 0 && mark <= 100) {
                        marks[i] = mark;
                        break;
                    }
                } else {
                    scanner.next();
                }

                System.out.println("Invalid mark. Enter a number from 0 to 100.");
            }
        }

        double average = GradeCalculator.calculateAverage(marks);
        boolean passed = GradeCalculator.hasPassed(average, passingMark);

        System.out.println("------------------------");
        System.out.printf("Average Mark: %.2f%n", average);
        System.out.println("Result: " + (passed ? "PASS" : "FAIL"));

        scanner.close();
    }
}
