import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

class Student {
    String id;
    String name;
    String course;
    String grade;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.course = "Not Enrolled";
        this.grade = "N/A";
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Course: " + course + " | Grade: " + grade;
    }
}

public class StudentManagementSystem extends JFrame {
    private ArrayList<Student> studentList = new ArrayList<>();

    public StudentManagementSystem() {
        setTitle("Student Management System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new StudentManagementSystem().setVisible(true);
            }
        });
    }
}
