import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

// Student class to hold all data related to a single student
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

    // This helps us display the student nicely in lists and text areas
    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Course: " + course + " | Grade: " + grade;
    }
}

public class StudentManagementSystem extends JFrame {
    
    // Data storage
    private ArrayList<Student> studentList = new ArrayList<>();
    private String[] availableCourses = {"CS 1102: Programming 1", "CS 1103: Programming 2", "MATH 1201: College Algebra"};

    // GUI Components that need to be updated dynamically
    private JTextArea viewStudentArea;
    private JComboBox<String> enrollStudentDropdown;
    private JComboBox<String> gradeStudentDropdown;

    public StudentManagementSystem() {
        // Set up the main window
        setTitle("Student Management System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Use a TabbedPane to keep the interface organized
        JTabbedPane tabs = new JTabbedPane();

        // Add our tabs
        tabs.addTab("Manage Students", createStudentTab());
        tabs.addTab("Enroll in Course", createEnrollmentTab());
        tabs.addTab("Manage Grades", createGradeTab());

        add(tabs, BorderLayout.CENTER);
    }

    // --- TAB 1: Student Management (Add, Update, View) ---
    private JPanel createStudentTab() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Top section for inputs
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

        // Bottom section for viewing
        viewStudentArea = new JTextArea();
        viewStudentArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(viewStudentArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Student Roster"));

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Event Handler: Add Student
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String id = idField.getText().trim();
                    String name = nameField.getText().trim();
                    
                    if (id.isEmpty() || name.isEmpty()) {
                        throw new Exception("ID and Name cannot be empty.");
                    }
                    // Validate ID is a number
                    Integer.parseInt(id); 

                    // Check for duplicate ID
                    for (Student s : studentList) {
                        if (s.id.equals(id)) {
                            JOptionPane.showMessageDialog(null, "Error: Student ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }

                    studentList.add(new Student(id, name));
                    refreshData(); // Dynamically update all screens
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

        // Event Handler: Update Student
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

    // --- TAB 2: Course Enrollment ---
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

        // Event Handler: Enroll Student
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

    // --- TAB 3: Grade Management ---
    private JPanel createGradeTab() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Select Enrolled Student:"));
        gradeStudentDropdown = new JComboBox<>();
        panel.add(gradeStudentDropdown);

        panel.add(new JLabel("Enter Letter Grade (A, B, C, D, F):"));
        JTextField gradeField = new JTextField();
        panel.add(gradeField);

        JButton gradeButton = new JButton("Assign Grade");
        panel.add(gradeButton);

        // Event Handler: Assign Grade
        gradeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = gradeStudentDropdown.getSelectedIndex();
                if (selectedIndex == -1) {
                    JOptionPane.showMessageDialog(null, "Please select a student first.");
                    return;
                }
                
                String grade = gradeField.getText().trim().toUpperCase();
                if (grade.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Grade field cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                studentList.get(selectedIndex).grade = grade;
                refreshData();
                gradeField.setText("");
                JOptionPane.showMessageDialog(null, "Grade assigned successfully!");
            }
        });

        return panel;
    }

    // --- Helper Method: Dynamically Update Interfaces ---
    private void refreshData() {
        // Refresh the text area showing all students
        viewStudentArea.setText("");
        for (Student s : studentList) {
            viewStudentArea.append(s.toString() + "\n");
        }

        // Refresh dropdowns so they reflect the latest names/IDs
        enrollStudentDropdown.removeAllItems();
        gradeStudentDropdown.removeAllItems();
        
        for (Student s : studentList) {
            String displayText = s.id + " - " + s.name;
            enrollStudentDropdown.addItem(displayText);
            gradeStudentDropdown.addItem(displayText);
        }
    }

    // --- Main Method ---
    public static void main(String[] args) {
        // Run the GUI on the Event Dispatch Thread (Best practice)
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new StudentManagementSystem().setVisible(true);
            }
        });
    }
}
