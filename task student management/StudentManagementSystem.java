import java.util.*;
import java.io.*;

public class StudentManagementSystem {

    private ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    // Remove Student
    public void removeStudent(int rollNumber) {
        students.removeIf(student -> student.getRollNumber() == rollNumber);
        System.out.println("Student removed successfully!");
    }

    // Search Student
    public Student searchStudent(int rollNumber) {
        for (Student student : students) {
            if (student.getRollNumber() == rollNumber) {
                return student;
            }
        }
        return null;
    }

    // Display All Students
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    // Save to File
    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter("students.txt")) {
            for (Student student : students) {
                writer.println(student.getRollNumber() + "," +
                               student.getName() + "," +
                               student.getGrade() + "," +
                               student.getCourse());
            }
            System.out.println("Data saved successfully!");
        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    // Load from File
    public void loadFromFile() {
        try (Scanner fileScanner = new Scanner(new File("students.txt"))) {
            while (fileScanner.hasNextLine()) {
                String[] data = fileScanner.nextLine().split(",");
                students.add(new Student(
                        data[1],
                        Integer.parseInt(data[0]),
                        data[2],
                        data[3]
                ));
            }
        } catch (Exception e) {
            System.out.println("No previous data found.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();

        sms.loadFromFile();

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Edit Student");
            System.out.println("6. Save Data");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty!");
                        break;
                    }

                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Grade: ");
                    String grade = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    sms.addStudent(new Student(name, roll, grade, course));
                    break;

                case 2:
                    System.out.print("Enter Roll Number: ");
                    sms.removeStudent(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Roll Number: ");
                    Student found = sms.searchStudent(sc.nextInt());

                    if (found != null)
                        System.out.println(found);
                    else
                        System.out.println("Student not found.");
                    break;

                case 4:
                    sms.displayStudents();
                    break;

                case 5:
                    System.out.print("Enter Roll Number: ");
                    int r = sc.nextInt();
                    sc.nextLine();

                    Student s = sms.searchStudent(r);

                    if (s != null) {
                        System.out.print("New Name: ");
                        s.setName(sc.nextLine());

                        System.out.print("New Grade: ");
                        s.setGrade(sc.nextLine());

                        System.out.print("New Course: ");
                        s.setCourse(sc.nextLine());

                        System.out.println("Student updated successfully!");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 6:
                    sms.saveToFile();
                    break;

                case 7:
                    sms.saveToFile();
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}

class Student {
    private String name;
    private int rollNumber;
    private String grade;
    private String course;

    public Student(String name, int rollNumber, String grade, String course) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return "Roll Number: " + rollNumber + ", Name: " + name + ", Grade: " + grade + ", Course: " + course;
    }
}
