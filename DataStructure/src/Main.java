
import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        int option;
        char letter;

        do {
            System.out.println("===MENU===");
            System.out.println("1) Add student");
            System.out.println("2) Set grade");
            System.out.println("3) Show students");
            System.out.println("4) Search student");
            System.out.println("5) Exit");

            do {
                System.out.println("Select an option: ");
                option = scanner.nextInt();
                scanner.nextLine();
                if (option < 1 || option > 5) {
                    System.out.println("Enter a valid option");
                }
            } while (option < 1 || option > 5);

        switch (option) {
            case 1:
                System.out.println("Add student: ");
                String addStudent = scanner.nextLine();

                students.add(new Student(addStudent, 0));
                break;
            case 2:
                boolean found = false;
                System.out.println("Name of the student: ");
                String name = scanner.nextLine();

                for (Student s : students) {
                    if (s.getFullName().equals(name)) {
                        System.out.println("Enter the grade: ");
                        double grade = scanner.nextDouble();
                        scanner.nextLine();
                        s.setGrade(grade);
                        System.out.println("Grade added it successfully");
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Student not found ");
                }
                break;
            case 3:
                if (students.isEmpty()) {
                    System.out.println("Student are not registered");
                } else {
                    System.out.println("=Students=");
                    for (Student student1 : students) {
                        student1.showInfo();
                    }
                }
                break;
            case 4:
                System.out.println("Enter the student to look for: ");
                String target = scanner.nextLine();

                boolean isFound = false;

                for (Student student1 : students) {
                    if (student1.getFullName().equals(target)) {
                        System.out.println("Student found out ");
                        isFound = true;
                        break;
                    }
                }
                if (!isFound) {
                    System.out.println("Not found it");
                }

                break;
            case 5:
                System.out.println("Exiting of the program");
                return;
            default:
                System.out.println("Invalid option");
                break;

        }
        System.out.println("Play again (y/n)");
        letter = scanner.next().charAt(0);
        scanner.nextLine();

        }while (letter == 'Y' || letter == 'y');


        scanner.close();
    }
}