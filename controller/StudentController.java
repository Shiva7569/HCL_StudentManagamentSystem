package controller;

import dao.StudentDAO;
import dao.StudentDAOImpl;
import java.sql.Date;
import java.util.Scanner;
import model.FullTimeStudent;
import model.PartTimeStudent;
import model.Student;
import view.StudentView;

public class StudentController {

    private StudentDAO dao = new StudentDAOImpl();
    private StudentView view = new StudentView();
    private Scanner sc = new Scanner(System.in);

    public void start() {

        while (true) {

            view.showMenu();
            int choice = readChoice();

            try {
                switch (choice) {

                    case 1: {
                        int id = inputInt("ID");
                        String fn = input("First Name");
                        String ln = input("Last Name");
                        Date doj = inputDate();

                        Student student =
                            new PartTimeStudent(id, fn, ln, doj);

                        dao.addStudent(student);
                        System.out.println("Part-Time Student Added");
                        break;
                    }

                    case 2: {
                        int id = inputInt("ID");
                        String fn = input("First Name");
                        String ln = input("Last Name");
                        Date doj = inputDate();

                        Student student =
                            new FullTimeStudent(id, fn, ln, doj);

                        dao.addStudent(student);
                        System.out.println("Full-Time Student Added");
                        break;
                    }

                    case 3:
                        System.out.print("Enter ID: ");
                        dao.deleteStudent(sc.nextInt());
                        break;

                    case 4:
                        dao.viewAll("id");
                        break;

                    case 5:
                        dao.viewAll("date_of_joining");
                        break;

                    case 6:
                        dao.viewAll("id");
                        break;

                    case 7:
                        dao.viewAll("first_name");
                        break;

                    case 8:
                        System.exit(0);
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.toString());
                e.printStackTrace();
            }
        }
    }

    private String input(String msg) {
        System.out.print(msg + ": ");
        return sc.next();
    }

    private int inputInt(String msg) {
        while (true) {
            System.out.print(msg + ": ");
            String token = sc.next();
            try {
                return Integer.parseInt(token);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid integer.");
            }
        }
    }

    private Date inputDate() {
        while (true) {
            System.out.print("Date (yyyy-mm-dd): ");
            String token = sc.next();
            try {
                return Date.valueOf(token);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid date format. Please enter date as yyyy-mm-dd.");
            }
        }
    }

    private int readChoice() {
        while (true) {
            String token = sc.next();
            try {
                return Integer.parseInt(token);
            } catch (NumberFormatException e) {
                System.out.print("Invalid choice. Enter choice: ");
            }
        }
    }
}
