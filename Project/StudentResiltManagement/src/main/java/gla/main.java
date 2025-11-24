package gla;

import java.util.ArrayList;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DatabaseManager db = new DatabaseManager();

        while (true) {
            System.out.println("\n===== STUDENT RESULT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    db.insertStudent(new Student(id, name, course, marks));
                    break;

                case 2:
                    ArrayList<Student> list = db.getAllStudents();
                    System.out.println("ID | Name | Course | Marks | Grade");
                    for (Student s : list) {
                        System.out.println(
                                s + " | " + Result.calculateGrade(s.getMarks())
                        );
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to Update: ");
                    int updId = sc.nextInt();
                    System.out.print("Enter New Marks: ");
                    int newMarks = sc.nextInt();
                    db.updateStudent(updId, newMarks);
                    break;

                case 4:
                    System.out.print("Enter Student ID to Delete: ");
                    int delId = sc.nextInt();
                    db.deleteStudent(delId);
                    break;

                case 5:
                    System.out.println("Exiting system...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
