import java.util.Scanner;

public class SimpleGrading {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            int[] scores = new int[3];
            System.out.println("Enter marks for 3 subjects (0-100):");

            for (int i = 0; i < 3; i++) {
                System.out.print("Subject " + (i + 1) + ": ");
                scores[i] = sc.nextInt();
            }

            int total = scores[0] + scores[1] + scores[2];

            double average = total / 3.0;

            String grade;
            if (average >= 90) {
                grade = "A";
            } else if (average >= 80) {
                grade = "B";
            } else if (average >= 70) {
                grade = "C";
            } else if (average >= 60) {
                grade = "D";
            } else {
                grade = "F";
            }
             
            boolean pass = (scores[0] >= 40) && (scores[1] >= 40) && (scores[2] >= 40);
            System.out.println("\n---- RESULT ----");
            System.out.println("Name: " + name);
            System.out.println("Marks: " + scores[0] + ", " + scores[1] + ", " + scores[2]);

            System.out.println("Total: " + total);
            System.out.printf("Average: %.2f\n", average);
            System.out.println("Grade: " + grade);
            System.out.println("Result: " + (pass ? "Pass" : "Fail"));
        }
    }
}