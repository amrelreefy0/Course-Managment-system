import java.util.ArrayList;
import java.util.List;

public class Student_system {
    List<Student> students;
    List<Course> courses;
    public Student_system() {
        students = new ArrayList<>();
        courses = new ArrayList<>();
    }
    void addCourse(Course course) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getCourseCode().equals(course.getCourseCode())) {
                System.out.println("Course already exists");
                return;
            }
        }
        courses.add(course);
        System.out.println("Course added!");
    }
    void addStudent(Student student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == student.getId()) {
                System.out.println("ID already exists");
                return;
            }
        }
        students.add(student);
    }
    void enrollStudent(int id , Course course) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                if (course.students.size() >= course.getMax_capacity()) {
                    students.get(i).operations.add("Enroll in "+course.getCourseCode()+" -> Error: Maximum number of students exceeded");
                    return;
                } else if (students.get(i).courses.contains(course)) {
                    students.get(i).operations.add("Enroll in "+ course.getCourseCode()+" -> Error: Already enrolled");
                }
                else {
                    students.get(i).courses.add(course);
                    course.students.add(students.get(i));
                    students.get(i).operations.add("Enroll in " + course.getCourseCode() + "-> Successfully enrolled");
                }
                return;
            }
        }
        System.out.println("Student not found");
    }
    String getLetterGrade(double grade) {
        if (grade >= 90) return "A";
        else if (grade >= 80) return "B";
        else if (grade >= 70) return "C";
        else if (grade >= 60) return "D";
        else return "F";
    }

    double getPoints(double grade) {
        if (grade >= 90) return 4.0;
        else if (grade >= 80) return 3.0;
        else if (grade >= 70) return 2.0;
        else if (grade >= 60) return 1.0;
        else return 0.0;
    }
    void addGrade(int id, Course course, double grade) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                if (grade < 0 || grade > 100) {
                    students.get(i).operations.add("Add Grade: "+course.getCourseCode() +" -> Error: Grade must be between 0 and 100");
                    return;
                }
                if (!students.get(i).courses.contains(course)) {
                    students.get(i).operations.add("Student not enrolled in this course!");
                    return;
                }
                students.get(i).grades.put(course, grade);
                students.get(i).operations.add("Add Grade: " + course.getCourseCode() + " -> " + grade + " -> " + getLetterGrade(grade) + " (" + getPoints(grade) + ")");
                return;
            }
        }
        System.out.println("Student not found!");
    }
    void getGpa(int id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                double total = 0;
                int count = 0;

                for (Course course : students.get(i).grades.keySet()) {
                    double grade = students.get(i).grades.get(course);
                    if (grade >= 90) total += 4.0;
                    else if (grade >= 80) total += 3.0;
                    else if (grade >= 70) total += 2.0;
                    else if (grade >= 60) total += 1.0;
                    else total += 0.0;
                    count++;
                }
                if (count == 0) {
                    System.out.println("No grades yet!");
                    return;
                }
                System.out.println("GPA: " + total / count);
                return;
            }
        }
        System.out.println("Student not found!");
    }
    void getTranscript(int id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                System.out.println("Student: [ID: " + id + " | Name: " + students.get(i).getName() + "]");
                for (int j = 0; j < students.get(i).operations.size(); j++) {
                    System.out.println(students.get(i).operations.get(j));
                }
                System.out.println("--- Transcript ---");
                for (Course course : students.get(i).grades.keySet()) {
                    double grade = students.get(i).grades.get(course);
                    System.out.println(course.getCourseCode() + " - " + course.getCourseName() + " | Grade: " + grade + " | " + getLetterGrade(grade) + " | " + getPoints(grade));
                }
                getGpa(id);
                return;
            }
        }
        System.out.println("Student not found!");
    }
    void removeStudent(int id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                students.remove(i);
                System.out.println("Student removed!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

}
