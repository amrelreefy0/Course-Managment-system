import java.util.*;

public class Main {
    public static void main(String[] args) {

        Student_system system = new Student_system();

        Course c1 = new Course("Data Structures", "CS101", 2);
        Course c2 = new Course("Algorithms", "CS102", 2);
        Course c3 = new Course("OOP", "CS103", 1);

        system.addCourse(c1);
        system.addCourse(c2);
        system.addCourse(c3);
        system.addCourse(c1);

        Student s1 = new Student("Ahmed", 1, 20);
        Student s2 = new Student("Ali", 2, 21);
        Student s3 = new Student("Sara", 3, 22);

        system.addStudent(s1);
        system.addStudent(s2);
        system.addStudent(s3);
        system.addStudent(new Student("Ahmed", 1, 20));

        system.enrollStudent(1, c1);
        system.enrollStudent(1, c1);
        system.enrollStudent(1, c2);
        system.enrollStudent(2, c3);
        system.enrollStudent(3, c3);
        system.enrollStudent(99, c1);

        system.addGrade(1, c1, 85);
        system.addGrade(1, c2, 92);
        system.addGrade(1, c1, 150);
        system.addGrade(1, c1, -10);
        system.addGrade(2, c2, 75);
        system.addGrade(99, c1, 85);

        system.getTranscript(1);
        System.out.println();
        system.getTranscript(2);

        System.out.println();
        system.removeStudent(3);
        system.removeStudent(99);
    }
}