import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int students = sc.nextInt();

        for (int i = 0; i < students; i++) {

            System.out.print("\nEnter student name: ");
            String name = sc.next();

            System.out.print("Enter number of subjects: ");
            int subjects = sc.nextInt();

            int[] marks = new int[subjects];

            int sum = 0;

            System.out.println("Enter marks:");
            for (int j = 0; j < subjects; j++) {
                marks[j] = sc.nextInt();
                sum += marks[j];
            }

            int highest = marks[0];
            int lowest = marks[0];

            for (int j = 0; j < subjects; j++) {
                if (marks[j] > highest) highest = marks[j];
                if (marks[j] < lowest) lowest = marks[j];
            }

            double average = (double) sum / subjects;

            // OUTPUT
            System.out.println("\n----- Student Report -----");
            System.out.println("Name: " + name);
            System.out.print("Marks: ");
            for (int j = 0; j < subjects; j++) {
                System.out.print(marks[j] + " ");
            }

            System.out.println("\nAverage: " + average);
            System.out.println("Highest: " + highest);
            System.out.println("Lowest: " + lowest);
        }

        sc.close();
    }
}