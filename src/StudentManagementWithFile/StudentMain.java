package StudentManagementWithFile;


import StudentManagementArrayList.Student;
import StudentManagementArrayList.StudentList;

import java.util.*;

public class StudentMain {

    private static Scanner scanner = new Scanner(System.in);
    private static StudentList studentList = new StudentList();
    public static ArrayList<StudentManagementArrayList.Student> students = new ArrayList<>();

    private static int choice;
    private static boolean exit = false;

    public static void main() {

        // load existing students when thw application starts
       // StudentList.readStudentFromFIle();

        do {

            System.out.println();
            System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");
            printMenuOption();
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();

            switch (choice){
                case 1:
                    addStudentData();
                    break;
                case 2:
                    StudentManagementArrayList.StudentList.displayStudentData();
                    break;
                case 3:
                    findStudentWithID();
                    break;
                case 4:
                    updateStudentData();
                    break;
                case 5:
                    deleteStudentWithID();
                    break;
                case 6:
                    System.out.println("Total students: " + StudentManagementArrayList.StudentList.getStudentCount());
                    break;
                case 7:
                    System.out.println("Under construction");
                    //StudentList.readStudentFromFIle();
                    //StudentList.saveStudentToFile();
                    break;
                case 8:
                    System.out.print("Enter the id >> ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    StudentManagementArrayList.StudentList.findStudentById_(id);
                    break;
                case 9:
                    displayStudentsByName();
                    break;
                case 10:
                    displayStudentsByGPA();
                    break;
                case 0:
                    exit = true;
                    System.out.println("Thank you for using the Student Management System.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }while (choice != 0);
    }

    public static void printMenuOption(){
        System.out.println("1. Add Student");
        System.out.println("2. Display Students");
        System.out.println("3. Find Student I");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Count Students");
        System.out.println("7. Save Students");
        System.out.println("8. Find Student I");
        System.out.println("9. Display Students by Name (Ascending)");
        System.out.println("10. Display Students by GPA (Descending)");
        System.out.println("0. Exit");
    }

    public static void addStudentData(){
        System.out.println("----- Add Student -----");
        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline character
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter GPA: ");
        double gpa = scanner.nextDouble();
        scanner.nextLine(); // Consume newline character
        System.out.print("Enter City: ");
        String city = scanner.nextLine();

        StudentManagementArrayList.Student student = new StudentManagementArrayList.Student(id, name, gpa, city, "MIT");
        StudentManagementArrayList.StudentList.addStudent(student);
        //StudentList.saveStudentToFile();
    }

    public static void findStudentWithID(){
        System.out.print("Enter student id: ");
        int searchID = scanner.nextInt();

        StudentManagementArrayList.Student found = StudentManagementArrayList.StudentList.findStudentById(searchID);

        if (found != null){
            found.displayStudent();
        } else {
            System.out.println("Student not found!");
        }
    }

    public static void updateStudentData() {
        System.out.print("Enter student ID: ");
        int updateId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter new name: ");
        String newName = scanner.nextLine();
        System.out.print("Enter new GPA: ");
        double newGPA = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter new City: ");
        String newCity = scanner.nextLine();

        boolean update = StudentManagementArrayList.StudentList.updateStudentData(updateId, newName, newGPA, newCity, "MTI");
        if (update) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    public static void deleteStudentWithID() {
        System.out.print("Enter student ID: ");
        int deleteId = scanner.nextInt();

        boolean delete = StudentManagementArrayList.StudentList.deleteStudent(deleteId);
        if (delete) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    public static void displayStudentsByName() {
        System.out.println("----- Students by Name (Ascending) -----");
        List<StudentManagementArrayList.Student> sortedStudents = new ArrayList<>(students);
        Collections.sort(sortedStudents, Comparator.comparing(StudentManagementArrayList.Student::getName));
        System.out.println("ID\tName\tGPA\tCity\tUniverity");
        System.out.println("******************************************");
        StudentManagementArrayList.StudentList.displayStudentData();
    }

    public static void displayStudentsByGPA() {
        System.out.println("----- Students by GPA (Descending) -----");
        List<StudentManagementArrayList.Student> sortedStudents = new ArrayList<>(students);
        Collections.sort(sortedStudents, Comparator.comparingDouble(Student::getGpa).reversed());
        System.out.println("ID\tName\tGPA\tCity\tUniverity");
        System.out.println("******************************************");
        StudentList.displayStudentData();
    }
}
