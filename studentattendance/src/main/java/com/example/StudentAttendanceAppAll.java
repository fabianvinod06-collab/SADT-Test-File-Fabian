package com.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;

class StudentAttendanceAppAll {

    // Main method to launch the application
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AttendanceGUI().setVisible(true));
    }

}

 class AttendanceGUI extends JFrame {

    private JTextField studentNameField, intakeYearField, monthField, courseField;
    private JComboBox<String> genderCombo;
    private JTable studentTable;
    private DefaultTableModel studentTableModel;

    private JTextField attendanceIdField;
    private JComboBox<String> attendanceStatusCombo;

    private final ArrayList<Student> studentRecords;
    private final ArrayList<Attendance> attendanceRecords;

    private int studentCounter = 1;
    private final HashMap<String, Integer> monthMapping;

    public AttendanceGUI() {

        studentRecords = new ArrayList<>();
        attendanceRecords = new ArrayList<>();
        monthMapping = new HashMap<>();
        initializeMonthMapping();

        setTitle("Student Attendance System");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Student Attendance System v1.0\nCreated by Your Name",
                "About", JOptionPane.INFORMATION_MESSAGE));
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);

        // GUI Components
        JPanel studentInputPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        JLabel studentNameLabel = new JLabel("Student Name:");
        studentNameField = new JTextField();
        JLabel intakeYearLabel = new JLabel("Intake Year:");
        intakeYearField = new JTextField();
        JLabel monthLabel = new JLabel("Month (e.g., JAN):");
        monthField = new JTextField();
        JLabel courseLabel = new JLabel("Course:");
        courseField = new JTextField();
        JLabel genderLabel = new JLabel("Gender:");
        genderCombo = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        JButton addStudentButton = new JButton("Add Student");
        addStudentButton.addActionListener(this::addStudentRecord);

        studentInputPanel.add(studentNameLabel);
        studentInputPanel.add(studentNameField);
        studentInputPanel.add(intakeYearLabel);
        studentInputPanel.add(intakeYearField);
        studentInputPanel.add(monthLabel);
        studentInputPanel.add(monthField);
        studentInputPanel.add(courseLabel);
        studentInputPanel.add(courseField);
        studentInputPanel.add(genderLabel);
        studentInputPanel.add(genderCombo);
        studentInputPanel.add(new JLabel());
        studentInputPanel.add(addStudentButton);

        // Table for displaying student records
        String[] studentColumnNames = {"ID", "Name", "Intake Year", "Month", "Course", "Gender"};
        studentTableModel = new DefaultTableModel(studentColumnNames, 0);
        studentTable = new JTable(studentTableModel);
        JScrollPane studentTableScrollPane = new JScrollPane(studentTable);

        // Attendance Input Panel
        JPanel attendanceInputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        JLabel attendanceIdLabel = new JLabel("Student ID:");
        attendanceIdField = new JTextField();
        JLabel attendanceStatusLabel = new JLabel("Attendance Status:");
        attendanceStatusCombo = new JComboBox<>(new String[]{"Present", "Absent", "Late"});
        JButton markAttendanceButton = new JButton("Mark Attendance");
        markAttendanceButton.addActionListener(this::markAttendanceRecord);

        attendanceInputPanel.add(attendanceIdLabel);
        attendanceInputPanel.add(attendanceIdField);
        attendanceInputPanel.add(attendanceStatusLabel);
        attendanceInputPanel.add(attendanceStatusCombo);
        attendanceInputPanel.add(new JLabel());
        attendanceInputPanel.add(markAttendanceButton);

        // Layout setup
        setLayout(new BorderLayout(10, 10));
        add(studentInputPanel, BorderLayout.NORTH);
        add(studentTableScrollPane, BorderLayout.CENTER);
        add(attendanceInputPanel, BorderLayout.SOUTH);
    }

    private void initializeMonthMapping() {
        monthMapping.put("JAN", 1);
        monthMapping.put("FEB", 2);
        monthMapping.put("MAR", 3);
        monthMapping.put("APR", 4);
        monthMapping.put("MAY", 5);
        monthMapping.put("JUN", 6);
        monthMapping.put("JUL", 7);
        monthMapping.put("AUG", 8);
        monthMapping.put("SEP", 9);
        monthMapping.put("OCT", 10);
        monthMapping.put("NOV", 11);
        monthMapping.put("DEC", 12);
    }

    // Add student record
    public void addStudentRecord(ActionEvent e) {
        String name = studentNameField.getText();
        String intakeYear = intakeYearField.getText();
        String month = monthField.getText().toUpperCase();
        String course = courseField.getText();
        String gender = (String) genderCombo.getSelectedItem();

        if (name.isEmpty() || intakeYear.isEmpty() || month.isEmpty() || course.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!monthMapping.containsKey(month)) {
            JOptionPane.showMessageDialog(this, "Invalid month. Use three-letter abbreviations (e.g., JAN, FEB).",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int monthValue = monthMapping.get(month);
        String genderCode = gender.equals("Male") ? "01" : gender.equals("Female") ? "02" : "03";
        String studentId = "S" + course.toUpperCase() + intakeYear + String.format("%02d", monthValue)
                + genderCode + String.format("%02d", studentCounter++);

        Student student = new Student(studentId, name, intakeYear, month, course, gender);
        studentRecords.add(student);

        // Update table
        studentTableModel.addRow(new Object[]{student.getId(), student.getName(), student.getIntakeYear(),
                student.getMonth(), student.getCourse(), student.getGender()});

        // Clear input fields
        studentNameField.setText("");
        intakeYearField.setText("");
        monthField.setText("");
        courseField.setText("");
        genderCombo.setSelectedIndex(0);
    }

    // Mark attendance record
    public void markAttendanceRecord(ActionEvent e) {
        String studentId = attendanceIdField.getText();
        String status = (String) attendanceStatusCombo.getSelectedItem();
        String date = java.time.LocalDate.now().toString();

        if (studentId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter the Student ID.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Student student = studentRecords.stream()
                .filter(s -> s.getId().equals(studentId))
                .findFirst()
                .orElse(null);

        if (student == null) {
            JOptionPane.showMessageDialog(this, "Student ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Attendance attendance = new Attendance(student, date, status);
        attendanceRecords.add(attendance);

        // Display attendance details
        JOptionPane.showMessageDialog(this,
                "Attendance Marked:\nID: " + student.getId() + "\nName: " + student.getName() +
                        "\nStatus: " + status + "\nDate: " + date,
                "Attendance Recorded", JOptionPane.INFORMATION_MESSAGE);

        // Clear input fields
        attendanceIdField.setText("");
        attendanceStatusCombo.setSelectedIndex(0);
    }

    // ====== GETTERS FOR TESTING ======
    public ArrayList<Student> getStudentRecords() {
        return studentRecords;
    }

    public ArrayList<Attendance> getAttendanceRecords() {
        return attendanceRecords;
    }

    public HashMap<String, Integer> getMonthMapping() {
        return monthMapping;
    }

    public JTextField getStudentNameField() {
        return studentNameField;
    }

    public JTextField getIntakeYearField() {
        return intakeYearField;
    }

    public JTextField getMonthField() {
        return monthField;
    }

    public JTextField getCourseField() {
        return courseField;
    }

    public JComboBox<String> getGenderCombo() {
        return genderCombo;
    }

    public JTextField getAttendanceIdField() {
        return attendanceIdField;
    }

    public JComboBox<String> getAttendanceStatusCombo() {
        return attendanceStatusCombo;
    }

}

class Student {

    private final String id;
    private final String name;
    private final String intakeYear;
    private final String month;
    private final String course;
    private final String gender;

    public Student(String id, String name, String intakeYear, String month, String course, String gender) {
        this.id = id;
        this.name = name;
        this.intakeYear = intakeYear;
        this.month = month;
        this.course = course;
        this.gender = gender;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getIntakeYear() { return intakeYear; }
    public String getMonth() { return month; }
    public String getCourse() { return course; }
    public String getGender() { return gender; }

}

class Attendance {

    private final Student student;
    private final String date;
    private final String status;

    public Attendance(Student student, String date, String status) {
        this.student = student;
        this.date = date;
        this.status = status;
    }

    public Student getStudent() { return student; }
    public String getDate() { return date; }
    public String getStatus() { return status; }

}

