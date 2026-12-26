package gradecalculator;

public class GradeCalculator {

    public static double calculateAverage(double[] marks) {

        if (marks == null || marks.length == 0) {
            throw new IllegalArgumentException("Marks cannot be empty.");
        }

        double total = 0;

        for (double mark : marks) {

            if (!Double.isFinite(mark) || mark < 0 || mark > 100) {
                throw new IllegalArgumentException(
                        "Marks must be between 0 and 100."
                );
            }

            total += mark;
        }

        return total / marks.length;
    }


    public static boolean hasPassed(double average, double passingMark) {

        if (!Double.isFinite(average) || average < 0 || average > 100) {
            throw new IllegalArgumentException("Invalid average mark.");
        }

        if (!Double.isFinite(passingMark) || passingMark < 0 || passingMark > 100) {
            throw new IllegalArgumentException("Invalid passing mark.");
        }

        return average >= passingMark;
    }

}
