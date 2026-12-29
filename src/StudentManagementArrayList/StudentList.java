package StudentManagementArrayList;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentList {

    public static ArrayList<Student> students = new ArrayList<>();
    public static String fileName = "StudentData.txt";

    public StudentList(){
        students = new ArrayList<>();
    }

    // =========================
    // ADD STUDENT
    // =========================
    public static void addStudent(Student student){
        // check for duplicate ID
        for (Student s : students){
            if (s.getId() == student.getId()){
                System.out.println("Student ID already exist!");
                return;
            }
        }
        // add student to the ArrayList<Student>
        students.add(student);
        //saveStudentToFile();
    }

    // =========================
    // DISPLAY STUDENT
    // =========================
    public static void displayStudentData(){
        // check if student list
        if (students.isEmpty()){
            System.out.println("No student data found!");
            return;
        }

        // loop through the list
        for (Student std : students){
            std.displayStudent();
        }
    }

    // =========================
    // FIND STUDENT BY ID 1
    // =========================
    public static Student findStudentById(int id){
        for (Student student : students){

            if (student.getId() == id){
                return student;
            }
        }
        return null;
    }

    // =========================
    // FIND STUDENT BY ID 2
    // =========================
    public static void findStudentById_(int id) {
        for (Student std : students) {

            if (std.getId() == id) {
                System.out.println(id + " is found!");
                std.displayStudent();
                return;
            }
        }
        System.out.println(id + " not found!");
    }

    // =========================
    // UPDATE STUDENT
    // =========================
    public static boolean updateStudentData(int id, String name, double gpa, String city, String university){
        // find the student ID
        Student student = findStudentById(id);

        if (student != null){
            student.setName(name);
            student.setGpa(gpa);
            student.setCity(city);

            return true;
        }
        return false;
    }

    // =========================
    // DELETE STUDENT
    // =========================
    public static boolean deleteStudent(int id){
        // find the student ID
        Student student = StudentList.findStudentById(id);

        if (student != null){
            students.remove(id);
            return true;
        }
        return false;
    }

    // =========================
    // COUNT STUDENT
    // =========================
    public static int getStudentCount() {
        return students.size();
    }

    // =========================
    // WRITE STUDENT TO FILE
    // =========================
    /* public static void saveStudentToFile() {
        try (BufferedWriter bufferedReader = new BufferedWriter(new FileWriter(fileName, true))){

            for (Student student : students){
                bufferedReader.write(student.toString() + "\n");
            }
            System.out.println("Student saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving students to file: " + e.getMessage());
        }
    } */

    // =========================
    // READ STUDENT FROM FILE
    // =========================
    /*public static void readStudentFromFIle(){
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName))){

            String line;

            while ((line = bufferedReader.readLine()) != null){
                String [] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                double GPA = Double.parseDouble(data[2]);
                String city = data[3];

                Student student = new Student(id, name, GPA, city, "MTI");
                student.displayStudent();
            }
        } catch (IOException e) {
            System.out.println("Error reading from student file : " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid student data in file.");

        }
    }*/
}
