import dao.StudentDAO;
import model.Student;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO studentDAO = new StudentDAO();
        int choice;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. View Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("First Name: "); String fn = sc.nextLine();
                    System.out.print("Last Name: "); String ln = sc.nextLine();
                    System.out.print("Email: "); String email = sc.nextLine();
                    System.out.print("DOB (YYYY-MM-DD): "); LocalDate dob = LocalDate.parse(sc.nextLine());
                    studentDAO.addStudent(new Student(fn, ln, email, dob));
                    break;
                case 2:
                    List<Student> students = studentDAO.getAllStudents();
                    for (Student s : students) {
                        System.out.println(s.getId() + " | " + s.getFirstName() + " " + s.getLastName() + " | " + s.getEmail() + " | " + s.getDateOfBirth());
                    }
                    break;
                case 3:
                    System.out.print("Enter Student ID: "); int id = sc.nextInt();
                    Student s = studentDAO.getStudentById(id);
                    if (s != null)
                        System.out.println(s.getId() + " | " + s.getFirstName() + " " + s.getLastName() + " | " + s.getEmail() + " | " + s.getDateOfBirth());
                    else
                        System.out.println("Student not found!");
                    break;
                case 4:
                    System.out.print("Enter Student ID to update: "); int uid = sc.nextInt();
                    sc.nextLine();
                    Student us = studentDAO.getStudentById(uid);
                    if (us != null) {
                        System.out.print("New First Name: "); us.setFirstName(sc.nextLine());
                        System.out.print("New Last Name: "); us.setLastName(sc.nextLine());
                        System.out.print("New Email: "); us.setEmail(sc.nextLine());
                        System.out.print("New DOB (YYYY-MM-DD): "); us.setDateOfBirth(LocalDate.parse(sc.nextLine()));
                        studentDAO.updateStudent(us);
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;
                case 5:
                    System.out.print("Enter Student ID to delete: "); int did = sc.nextInt();
                    studentDAO.deleteStudent(did);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}