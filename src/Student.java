import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Student {
    private String name;
    private int id;
    private int age;
    List<Course> courses;
    HashMap<Course, Double> grades;
    List<String> operations;
    public Student(String name, int id, int age) {
        this.name = name;
        this.age = age;
        this.id = id;
        this.courses = new ArrayList<>();
        this.grades = new HashMap<>();
        this.operations = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
