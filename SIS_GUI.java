
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
// student class

class Student {

    int id;
    String name;
    ArrayList<String> courses = new ArrayList<>();

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Course {

    String code;
    String name;
    int seats;

    Course(String code, String name, int seats) {
        this.code = code;
        this.name = name;
        this.seats = seats;
    }
}

public final class SIS_GUI extends JFrame {

    private static final long serialVersionUID = 1L;

    ArrayList<Student> students = new ArrayList<>();
    ArrayList<Course> courses = new ArrayList<>();
    HashMap<Integer, Student> studentIndex = new HashMap<>();
    JTable studentTable, courseTable;
    DefaultTableModel studentModel, courseModel;

    JTextField studentIdField, studentNameField;
    JTextField courseCodeField, courseNameField, seatsField;
    JTextField regStudentIdField, regCourseCodeField;
    private PopupMenu ClearBtn;

    public SIS_GUI() {
        setTitle("Student Information System - SIS");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JOptionPane.showMessageDialog(
                this,
                "Welcome Student!\nWelcome to Student Information System (SIS)\nDeveloped by: Lana Bushnaq",
                "Welcome",
                JOptionPane.INFORMATION_MESSAGE);

        for (int i = 1; i <= 1000; i++) {
            students.add(new Student(i, "Student " + i));
            for (Student s : students) {
                studentIndex.put(s.id, s);
            }
        }

        courses.add(new Course("CS101", "Programming", 2));
        courses.add(new Course("CS102", "Database", 1));
        courses.add(new Course("CS103", "Networks", 0));
        JTabbedPane tabs = new JTabbedPane();

        tabs.add("Students", createStudentPanel());
        tabs.add("Courses", createCoursePanel());
        tabs.add("Registration", createRegistrationPanel());

        add(tabs);
        refreshTables();
    }

    JPanel createStudentPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        studentModel = new DefaultTableModel(new String[]{"Student ID", "Name", "Registered Courses"}, 0);
        studentTable = new JTable(studentModel);
        panel.add(new JScrollPane(studentTable), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(2, 6, 10, 10));
        studentIdField = new JTextField();
        studentNameField = new JTextField();

        JButton addBtn = new JButton("Add Student");
        JButton updateBtn = new JButton("Update Student");
        JButton deleteBtn = new JButton("Delete Student");
        JButton searchBtn = new JButton("Search Student");
        JButton clearBtn = new JButton("clear");
        form.add(new JLabel("Student ID:"));

        form.add(studentIdField);
        form.add(new JLabel("Student Name:"));
        form.add(studentNameField);
        form.add(addBtn);
        form.add(updateBtn);
        form.add(deleteBtn);
        form.add(searchBtn);
        form.add(clearBtn);
        panel.add(form, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> addStudent());
        updateBtn.addActionListener(e -> updateStudent());
        deleteBtn.addActionListener(e -> deleteStudent());
        searchBtn.addActionListener(e -> searchStudent());
        // Clear input fields
        clearBtn.addActionListener(e -> {
            studentIdField.setText("");
            studentNameField.setText("");
        });
        return panel;
    }

    JPanel createCoursePanel() {
        JPanel panel = new JPanel(new BorderLayout());

        courseModel = new DefaultTableModel(new String[]{"Course Code", "Course Name", "Seats"}, 0);
        courseTable = new JTable(courseModel);
        panel.add(new JScrollPane(courseTable), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(2, 6, 10, 10));
        courseCodeField = new JTextField();
        courseNameField = new JTextField();
        seatsField = new JTextField();

        JButton addBtn = new JButton("Add Course");
        JButton updateBtn = new JButton("Update Course");
        JButton deleteBtn = new JButton("Delete Course");
        JButton clearBtn = new JButton("Clear");
        form.add(new JLabel("Course Code:"));
        form.add(courseCodeField);
        form.add(new JLabel("Course Name:"));
        form.add(courseNameField);
        form.add(new JLabel("Seats:"));
        form.add(seatsField);
        form.add(addBtn);
        form.add(updateBtn);
        form.add(deleteBtn);

        panel.add(form, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> addCourse());
        updateBtn.addActionListener(e -> updateCourse());
        deleteBtn.addActionListener(e -> deleteCourse());

        return panel;
    }

    JPanel createRegistrationPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Register Student in Course", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(4, 2, 15, 15));
        form.setBorder(BorderFactory.createEmptyBorder(80, 200, 80, 200));

        regStudentIdField = new JTextField();
        regCourseCodeField = new JTextField();

        JButton registerBtn = new JButton("Register Course");

        form.add(new JLabel("Student ID:"));
        form.add(regStudentIdField);
        form.add(new JLabel("Course Code:"));
        form.add(regCourseCodeField);
        form.add(new JLabel(""));
        form.add(registerBtn);

        panel.add(form, BorderLayout.CENTER);

        registerBtn.addActionListener(e -> registerStudentInCourse());

        return panel;
    }

    void sortStudents() {
        students.sort(Comparator.comparingInt(s -> s.id));
    }

    void sortCourses() {
        courses.sort(Comparator.comparing(c -> c.code));
    }

    int binarySearchStudent(int id) {
        sortStudents();
        int low = 0, high = students.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (students.get(mid).id == id) {
                return mid;
            } else if (id < students.get(mid).id) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return -1;
    }

    Student improvedSearchStudent(int id) {
        return studentIndex.get(id);

    }

    int binarySearchCourse(String code) {
        sortCourses();
        int low = 0, high = courses.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int result = code.compareToIgnoreCase(courses.get(mid).code);

            if (result == 0) {
                return mid;
            } else if (result < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return -1;
    }

    void addStudent() {
        try {
            int id = Integer.parseInt(studentIdField.getText());
            String name = studentNameField.getText();
            //  Check empty student name
            if (name.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Student name cannot be empty.");
                return;
            }
            if (binarySearchStudent(id) != -1) {
                JOptionPane.showMessageDialog(this, "Student already exists.");
                return;
            }

            students.add(new Student(id, name));
            refreshTables();
            JOptionPane.showMessageDialog(this, "Student added successfully.");
        } catch (HeadlessException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid student data.");
        }
    }

    void updateStudent() {
        try {
            int id = Integer.parseInt(studentIdField.getText());
            int index = binarySearchStudent(id);

            if (index == -1) {
                JOptionPane.showMessageDialog(this, "Student not found.");
                return;
            }

            students.get(index).name = studentNameField.getText();
            refreshTables();
            JOptionPane.showMessageDialog(this, "Student updated successfully.");
        } catch (HeadlessException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid student data.");
        }
    }

    void deleteStudent() {
        try {
            int id = Integer.parseInt(studentIdField.getText());
            int index = binarySearchStudent(id);

            if (index == -1) {
                JOptionPane.showMessageDialog(this, "Student not found.");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this student?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
            students.remove(index);
            refreshTables();
            JOptionPane.showMessageDialog(this, "Student deleted successfully.");
        } catch (HeadlessException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid student ID.");
        }
    }

    void addCourse() {
        try {
            String code = courseCodeField.getText();
            String name = courseNameField.getText();
            int seats = Integer.parseInt(seatsField.getText());

            if (binarySearchCourse(code) != -1) {
                JOptionPane.showMessageDialog(this, "Course already exists.");
                return;
            }

            courses.add(new Course(code, name, seats));
            refreshTables();
            JOptionPane.showMessageDialog(this, "Course added successfully.");
        } catch (HeadlessException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid course data.");
        }
    }

    void updateCourse() {
        try {
            String code = courseCodeField.getText();
            int index = binarySearchCourse(code);

            if (index == -1) {
                JOptionPane.showMessageDialog(this, "Course not found.");
                return;
            }

            courses.get(index).name = courseNameField.getText();
            courses.get(index).seats = Integer.parseInt(seatsField.getText());
            refreshTables();
            JOptionPane.showMessageDialog(this, "Course updated successfully.");
        } catch (HeadlessException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid course data.");
        }
    }

    void deleteCourse() {
        String code = courseCodeField.getText();
        int index = binarySearchCourse(code);

        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Student not found.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        students.remove(index);
        refreshTables();
        JOptionPane.showMessageDialog(this, "Student deleted successfully.");
    }

    void registerStudentInCourse() {
        try {
            int studentId = Integer.parseInt(regStudentIdField.getText());
            String courseCode = regCourseCodeField.getText();

            int studentIndex = binarySearchStudent(studentId);
            int courseIndex = binarySearchCourse(courseCode);
            if (studentIndex == -1) {
                JOptionPane.showMessageDialog(this, "Student ID not found.");
                return;
            }

            if (courseIndex == -1) {
                JOptionPane.showMessageDialog(this, "Course code not found.");
                return;
            }

            Student student = students.get(studentIndex);
            Course course = courses.get(courseIndex);

            if (student.courses.contains(course.code)) {
                JOptionPane.showMessageDialog(this, "Student already registered in this course.");
                return;
            }

            if (course.seats <= 0) {
                JOptionPane.showMessageDialog(this, "No available seats in this course.");
                return;
            }

            student.courses.add(course.code);
            course.seats--;
            JOptionPane.showMessageDialog(
                    this,
                    "Course registered successfully.\nRemaining Seats: "
                    + course.seats);
            refreshTables();

        } catch (HeadlessException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid registration data.");
        }
    }

    void refreshTables() {
        sortStudents();
        sortCourses();

        studentModel.setRowCount(0);
        for (Student s : students) {
            studentModel.addRow(new Object[]{s.id, s.name, s.courses});
        }

        courseModel.setRowCount(0);
        for (Course c : courses) {
            courseModel.addRow(new Object[]{c.code, c.name, c.seats});
        }
    }

    public static void main(String[] args) {
        new SIS_GUI().setVisible(true);
    }

    private void searchStudent() {
        try {
            int id = Integer.parseInt(studentIdField.getText());

            long startTime = System.nanoTime();
            Student student = improvedSearchStudent(id);
            long endTime = System.nanoTime();

            System.out.println("Improved Search Time = "
                    + (endTime - startTime) + " ns");

            if (student == null) {
                JOptionPane.showMessageDialog(this,
                        "Student not found");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Student Found!\n"
                        + "ID: " + student.id
                        + "\nName: " + student.name
                        + "\nCourses: " + student.courses);
            }

        } catch (HeadlessException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid Student ID");
        }
    }
}
