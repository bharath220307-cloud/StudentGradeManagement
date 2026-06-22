import java.util.Scanner;

class Student {
    String name;
    int[] marks = new int[3];

    public void inputDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter marks for Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }
    }

    public double calculateAverage() {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total / 3.0;
    }

    public String getGrade() {
        double avg = calculateAverage();

        if (avg >= 80)
            return "A";
        else if (avg >= 60)
            return "B";
        else if (avg >= 40)
            return "C";
        else
            return "Fail";
    }

    public void displayReport() {
        System.out.println("\n----- Student Report -----");
        System.out.println("Name: " + name);

        for (int i = 0; i < 3; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
        }

        System.out.println("Average: " + calculateAverage());
        System.out.println("Grade: " + getGrade());
    }
}

public class StudentGradeManagement {
    public static void main(String[] args) {
        Student student = new Student();

        student.inputDetails();
        student.displayReport();
    }
}