import java.util.Scanner;

public class GradeStatistics {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] grades = new double[10];
        int count = 0;

        System.out.println("Enter 10 grades (floating-point numbers between 0 and 100):");

        while (count < 10) {
            System.out.print("Grade " + (count + 1) + ": ");
            if (scanner.hasNextDouble()) {
                double grade = scanner.nextDouble();
                if (grade >= 0 && grade <= 100) {
                    grades[count] = grade;
                    count++;
                } else {
                    System.out.println("Grade must be between 0 and 100. Try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                scanner.next(); // clear invalid input
            }
        }

        double sum = 0;
        double max = grades[0];
        double min = grades[0];

        for (double grade : grades) {
            sum += grade;
            if (grade > max) max = grade;
            if (grade < min) min = grade;
        }

        double average = sum / grades.length;

        System.out.println("\n--- Grade Statistics ---");
        System.out.printf("Average Grade: %.2f%n", average);
        System.out.printf("Highest Grade: %.2f%n", max);
        System.out.printf("Lowest Grade: %.2f%n", min);

        scanner.close();
    }
}
