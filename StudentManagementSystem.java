
import java.util.ArrayList;
import java.util.Scanner;

// Student Class
class Student {

    private int id;
    private String name;
    private int age;
    private String course;
    private double marks;

    // Constructor
    public Student(int id, String name, int age,
                   String course, double marks) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.marks = marks;
    }

    // Getter Methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public double getMarks() {
        return marks;
    }

    // Setter Methods
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    // Calculate Percentage
    public double calculatePercentage() {
        return marks;
    }

    // Display Student Details
    public void displayStudent() {

        System.out.println("--------------------------------");
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Percentage: "
                + calculatePercentage() + "%");
        System.out.println("--------------------------------");
    }
}


// Main Class
public class StudentManagementSystem {

    static ArrayList<Student> students =
            new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    // Add Student
    public static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findStudent(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Marks (out of 100): ");
        double marks = sc.nextDouble();

        if (age <= 0 || marks < 0 || marks > 100) {
            System.out.println("Invalid age or marks!");
            return;
        }

        Student student = new Student(
                id, name, age, course, marks
        );

        students.add(student);

        System.out.println("Student Added Successfully!");
    }


    // Display All Students
    public static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No Student Records Found!");
            return;
        }

        System.out.println("\n===== STUDENT RECORDS =====");

        for (Student s : students) {
            s.displayStudent();
        }
    }


    // Search Student
    public static void searchStudent() {

        System.out.print("Enter Student ID to Search: ");
        int id = sc.nextInt();

        Student student = findStudent(id);

        if (student != null) {
            System.out.println("Student Found!");
            student.displayStudent();
        } else {
            System.out.println("Student Not Found!");
        }
    }


    // Find Student by ID
    public static Student findStudent(int id) {

        for (Student s : students) {

            if (s.getId() == id) {
                return s;
            }
        }

        return null;
    }


    // Update Student
    public static void updateStudent() {

        System.out.print("Enter Student ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student Not Found!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Course: ");
        String course = sc.nextLine();

        System.out.print("Enter New Marks: ");
        double marks = sc.nextDouble();

        if (age <= 0 || marks < 0 || marks > 100) {
            System.out.println("Invalid age or marks!");
            return;
        }

        student.setName(name);
        student.setAge(age);
        student.setCourse(course);
        student.setMarks(marks);

        System.out.println("Student Updated Successfully!");
    }


    // Delete Student
    public static void deleteStudent() {

        System.out.print("Enter Student ID to Delete: ");
        int id = sc.nextInt();

        Student student = findStudent(id);

        if (student != null) {

            students.remove(student);

            System.out.println("Student Deleted Successfully!");

        } else {

            System.out.println("Student Not Found!");
        }
    }


    // Main Method
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.println("================================");

            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println(
                        "Thank You for Using Student Management System!"
                    );
                
                        
                    );
                    break;
                   

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
