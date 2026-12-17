
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int[] marks;
    int total;
    int highest;
    int lowest;
    double average;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;

        total = 0;
        highest = marks[0];
        lowest = marks[0];

        for (int mark : marks) {
            total += mark;

            if (mark > highest) {
                highest = mark;
            }

            if (mark < lowest) {
                lowest = mark;
            }
        }

        average = (double) total / marks.length;
    }

    void displayReport() {
        System.out.println("\n----- Student Report -----");
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.printf("Average Marks: %.2f%n", average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n===== Student Grade Tracker =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Student Reports");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Number of Subjects: ");
                int n = sc.nextInt();

                if (n <= 0) {
                    System.out.println("Number of subjects must be positive.");
                    continue;
                }

                int[] marks = new int[n];

                for (int i = 0; i < n; i++) {
                    System.out.print("Enter marks for Subject "
                            + (i + 1) + " (0-100): ");

                    marks[i] = sc.nextInt();

                    if (marks[i] < 0 || marks[i] > 100) {
                        System.out.println("Invalid marks! Enter 0 to 100.");
                        i--;
                    }
                }

                students.add(new Student(name, marks));
                System.out.println("Student added successfully!");

            } else if (choice == 2) {

                if (students.isEmpty()) {
                    System.out.println("No student records available.");
                } else {
                    for (Student student : students) {
                        student.displayReport();
                    }
                }

            } else if (choice == 3) {

                System.out.println("Thank you for using Student Grade Tracker!");
                break;

            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }
}
