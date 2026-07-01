import java.util.ArrayList;
import java.util.Scanner;
public class GradeManager {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        int n;
        // Number of students validation 
        while (true) {
            try {
                System.out.print("Enter number of students: ");
                n = Integer.parseInt(sc.nextLine());

                if (n <= 0) {
                    System.out.println("==Number must be greater than 0.==");
                    continue;
                }

                break;

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));
            String name;
            int marks;
            // Name validation
            while (true) {
                System.out.print("Enter Name: ");
                name = sc.nextLine().trim();
                if (!name.isEmpty()) {
                    break;
                }
                System.out.println("Name cannot be empty.");
            }

            // Marks validation
            while (true) {
                try {
                    System.out.print("Enter Marks (0-100): ");
                    marks = Integer.parseInt(sc.nextLine());

                    if (marks < 0 || marks > 100) {
                        System.out.println("Marks must be between 0 and 100.");
                        continue;
                    }

                    break;

                } catch (NumberFormatException e) {
                    System.out.println("Please enter valid marks.");
                }
            }

            students.add(new Student(name, marks));
        }

        // Calculations
        int highest = students.get(0).marks;
        int lowest = students.get(0).marks;
        String topper = students.get(0).name;

        double total = 0;

        for (Student s : students) {

            total += s.marks;

            if (s.marks > highest) {
                highest = s.marks;
                topper = s.name;
            }

            if (s.marks < lowest) {
                lowest = s.marks;
            }
        }

        double average = total / students.size();

        // Report
        System.out.println("\n=================================");
        System.out.println("      STUDENT GRADE REPORT");
        System.out.println("=================================");

        for (Student s : students) {

            String grade;

            if (s.marks >= 90)
                grade = "A";
            else if (s.marks >= 75)
                grade = "B";
            else if (s.marks >= 60)
                grade = "C";
            else
                grade = "D";

            System.out.println(
                    "Name: " + s.name +
                    " | Marks: " + s.marks +
                    " | Grade: " + grade);
        }

        System.out.println("\n---------------------------------");
        System.out.printf("Average Score : %.2f%n", average);
        System.out.println("Highest Score : " + highest);
        System.out.println("Lowest Score  : " + lowest);
        System.out.println("Topper        : " + topper);
        System.out.println("----------------------------------------");

        sc.close();
    }
}