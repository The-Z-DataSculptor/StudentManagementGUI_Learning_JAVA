import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
    private String[] availableCourses = {"CS 1102: Programming 1", "CS 1103: Programming 2", "MATH 1201: College Algebra"};

    private JTextArea viewStudentArea;
    private JComboBox<String> enrollStudentDropdown;

    public StudentManagementSystem() {
        setTitle("Student Management System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Manage Students", createStudentTab());
        tabs.addTab("Enroll in Course", createEnrollmentTab());
        add(tabs, BorderLayout.CENTER);
    }

    private JPanel createStudentTab() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add / Update Student"));
        
        inputPanel.add(new JLabel("Student ID (Numbers only):"));
        JTextField idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Student Name:"));
        JTextField nameField = new JTextField();
        inputPanel.add(nameField);

        JButton addButton = new JButton("Add Student");
        JButton updateButton = new JButton("Update Name");
        inputPanel.add(addButton);
        inputPanel.add(updateButton);

        viewStudentArea = new JTextArea();
        viewStudentArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(viewStudentArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Student Roster"));

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String id = idField.getText().trim();
                    String name = nameField.getText().trim();
                    if (id.isEmpty() || name.isEmpty()) {
                        throw new Exception("ID and Name cannot be empty.");
                    }
                    Integer.parseInt(id);

                    for (Student s : studentList) {
                        if (s.id.equals(id)) {
                            JOptionPane.showMessageDialog(null, "Error: Student ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }

                    studentList.add(new Student(id, name));
                    refreshData();
                    idField.setText("");
                    nameField.setText("");
                    JOptionPane.showMessageDialog(null, "Student added successfully!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Error: Student ID must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = idField.getText().trim();
                String newName = nameField.getText().trim();
                boolean found = false;
                for (Student s : studentList) {
                    if (s.id.equals(id)) {
                        s.name = newName;
                        found = true;
                        break;
                    }
                }
                if (found) {
                    refreshData();
                    JOptionPane.showMessageDialog(null, "Student updated successfully!");
                } else {
                    JOptionPane.showMessageDialog(null, "Student ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        return panel;
    }

    private JPanel createEnrollmentTab() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Select Student:"));
        enrollStudentDropdown = new JComboBox<>();
        panel.add(enrollStudentDropdown);

        panel.add(new JLabel("Select Course:"));
        JComboBox<String> courseDropdown = new JComboBox<>(availableCourses);
        panel.add(courseDropdown);

        JButton enrollButton = new JButton("Enroll Student");
        panel.add(enrollButton);

        enrollButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = enrollStudentDropdown.getSelectedIndex();
                if (selectedIndex == -1) {
                    JOptionPane.showMessageDialog(null, "Please select a student first.");
                    return;
                }
                String selectedCourse = (String) courseDropdown.getSelectedItem();
                studentList.get(selectedIndex).course = selectedCourse;
                refreshData();
                JOptionPane.showMessageDialog(null, "Student successfully enrolled in " + selectedCourse);
            }
        });

        return panel;
    }

    private void refreshData() {
        viewStudentArea.setText("");
        for (Student s : studentList) {
            viewStudentArea.append(s.toString() + "\n");
        }
        if (enrollStudentDropdown != null) {
            enrollStudentDropdown.removeAllItems();
            for (Student s : studentList) {
                enrollStudentDropdown.addItem(s.id + " - " + s.name);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new StudentManagementSystem().setVisible(true);
            }
        });
    }
}
