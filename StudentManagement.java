import java.util.Scanner;

class Student {

    private int rollNo;
    private String name;
    private int marks1;
    private int marks2;
    private int marks3;

    // Constructor
    Student(int rollNo, String name, int marks1, int marks2, int marks3) {

        this.rollNo = rollNo;
        this.name = name;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }

    // Calculate total
    int calculateTotal() {
        return marks1 + marks2 + marks3;
    }

    // Calculate average
    double calculateAverage() {
        return calculateTotal() / 3.0;
    }

    // Calculate grade
    char calculateGrade() {

        double average = calculateAverage();

        if (average >= 90)
            return 'A';
        else if (average >= 75)
            return 'B';
        else if (average >= 60)
            return 'C';
        else if (average >= 50)
            return 'D';
        else
            return 'F';
    }

    // Display student details
    void display() {

        System.out.println("\n----- Student Details -----");
        System.out.println("Roll No  : " + rollNo);
        System.out.println("Name     : " + name);
        System.out.println("Marks 1  : " + marks1);
        System.out.println("Marks 2  : " + marks2);
        System.out.println("Marks 3  : " + marks3);
        System.out.println("Total    : " + calculateTotal());
        System.out.println("Average  : " + calculateAverage());
        System.out.println("Grade    : " + calculateGrade());
    }
}

public class StudentManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks in Subject 1: ");
        int marks1 = sc.nextInt();

        System.out.print("Enter Marks in Subject 2: ");
        int marks2 = sc.nextInt();

        System.out.print("Enter Marks in Subject 3: ");
        int marks3 = sc.nextInt();

        // Creating Student object
        Student s = new Student(
            rollNo, name, marks1, marks2, marks3
        );

        // Display details
        s.display();

        sc.close();
    }
}