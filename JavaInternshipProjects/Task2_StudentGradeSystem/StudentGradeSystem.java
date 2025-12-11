import java.util.Scanner;

// Class to represent a Student
class Student {
    String name;
    int[] marks = new int[3];
    double average;
    char grade;

    // Method to calculate average and grade
    void calculateGrade() {
        int sum = 0;

        for (int i = 0; i < marks.length; i++) {
            sum += marks[i];
        }

        average = sum / 3.0;

        if (average >= 75) {
            grade = 'A';
        } else if (average >= 60) {
            grade = 'B';
        } else if (average >= 50) {
            grade = 'C';
        } else {
            grade = 'F';
        }
    }

    // Method to display student report
    void displayReport() {
        System.out.println("\n===== STUDENT REPORT =====");
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks[0] + ", " + marks[1] + ", " + marks[2]);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
    }
}

// Main class
public class StudentGradeSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student s = new Student();

        // Input name
        System.out.print("Enter student name: ");
        s.name = sc.nextLine();

        // Input marks
        System.out.println("Enter marks for 3 subjects:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            s.marks[i] = sc.nextInt();
        }

        // Calculate grade
        s.calculateGrade();

        // Display report
        s.displayReport();

        sc.close();
    }
}


