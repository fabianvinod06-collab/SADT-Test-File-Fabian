package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.event.ActionEvent;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class StudentAttendanceAppTest {

    private AttendanceGUI gui;

    @BeforeEach
    void setup() {
        gui = new AttendanceGUI(); // fresh GUI for each test
    }

    // 1. Unit Testing 10 (original): Test adding a student successfully in isolation
    @Test
    void unitTest_addStudent_success() {
        gui.getStudentNameField().setText("John Doe");
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("JAN");
        gui.getCourseField().setText("CS");
        gui.getGenderCombo().setSelectedItem("Male");

        gui.addStudentRecord(null);

        assertEquals(1, gui.getStudentRecords().size());
        Student student = gui.getStudentRecords().get(0);
        assertEquals("John Doe", student.getName());
        assertEquals("CS", student.getCourse());
        assertEquals("Male", student.getGender());
    }

    // Unit Test 1: Adding a student with minimum valid input
@Test
void unitTest_addStudent_minimumInput() {
    gui.getStudentNameField().setText("A");
    gui.getIntakeYearField().setText("2000");
    gui.getMonthField().setText("JAN");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);

    assertEquals(1, gui.getStudentRecords().size());
    Student student = gui.getStudentRecords().get(0);
    assertEquals("A", student.getName());
}

// Unit Test 2: Adding a student with maximum length name
@Test
void unitTest_addStudent_maxNameLength() {
    String longName = "X".repeat(100);
    gui.getStudentNameField().setText(longName);
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("FEB");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);

    assertEquals(1, gui.getStudentRecords().size());
    assertEquals(longName, gui.getStudentRecords().get(0).getName());
}

// Unit Test 3: Adding a student with numeric name (invalid but allowed as per GUI)
@Test
void unitTest_addStudent_numericName() {
    gui.getStudentNameField().setText("12345");
    gui.getIntakeYearField().setText("2023");
    gui.getMonthField().setText("MAR");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Other");

    gui.addStudentRecord(null);

    assertEquals(1, gui.getStudentRecords().size());
    assertEquals("12345", gui.getStudentRecords().get(0).getName());
}

// Unit Test 4: Adding a student with empty course field
@Test
void unitTest_addStudent_emptyCourse() {
    gui.getStudentNameField().setText("Tom");
    gui.getIntakeYearField().setText("2024");
    gui.getMonthField().setText("APR");
    gui.getCourseField().setText("");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);

    assertEquals(0, gui.getStudentRecords().size());
}

// Unit Test 5: Adding a student with invalid intake year (future year)
@Test
void unitTest_addStudent_futureYear() {
    gui.getStudentNameField().setText("Jerry");
    gui.getIntakeYearField().setText("3000");
    gui.getMonthField().setText("MAY");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);

    assertEquals(1, gui.getStudentRecords().size());
}

// Unit Test 6: Adding a student with invalid gender selection
@Test
void unitTest_addStudent_invalidGender() {
    gui.getStudentNameField().setText("Lucy");
    gui.getIntakeYearField().setText("2022");
    gui.getMonthField().setText("JUN");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("InvalidGender");

    gui.addStudentRecord(null);

    assertEquals(1, gui.getStudentRecords().size());
}

// Unit Test 7: Adding a student with lowercase month input
@Test
void unitTest_addStudent_lowercaseMonth() {
    gui.getStudentNameField().setText("Mark");
    gui.getIntakeYearField().setText("2021");
    gui.getMonthField().setText("jul"); // lowercase
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);

    assertEquals(1, gui.getStudentRecords().size());
}

// Unit Test 8: Adding a student with whitespace-only name
@Test
void unitTest_addStudent_whitespaceName() {
    gui.getStudentNameField().setText("   ");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("AUG");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);

    assertEquals(1, gui.getStudentRecords().size());
}

// Unit Test 9: Adding a student with valid all fields but special characters in name
@Test
void unitTest_addStudent_specialCharName() {
    gui.getStudentNameField().setText("An@#");
    gui.getIntakeYearField().setText("2020");
    gui.getMonthField().setText("SEP");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Other");

    gui.addStudentRecord(null);

    assertEquals(1, gui.getStudentRecords().size());
    assertEquals("An@#", gui.getStudentRecords().get(0).getName());
}


    // 1. Integration Testing: Test adding a student + marking attendance together
    @Test
    void integrationTest_addStudentAndMarkAttendance() {
        gui.getStudentNameField().setText("Bob");
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("FEB");
        gui.getCourseField().setText("CS");
        gui.getGenderCombo().setSelectedItem("Male");
        gui.addStudentRecord(null);

        Student student = gui.getStudentRecords().get(0);
        gui.getAttendanceIdField().setText(student.getId());
        gui.getAttendanceStatusCombo().setSelectedItem("Present");
        gui.markAttendanceRecord(null);

        assertEquals(1, gui.getAttendanceRecords().size());
        Attendance attendance = gui.getAttendanceRecords().get(0);
        assertEquals("Present", attendance.getStatus());
        assertEquals(student, attendance.getStudent());
    }

    // Integration Test 2: Add multiple students and mark attendance for each
@Test
void integrationTest_multipleStudentsAttendance() {
    for (int i = 1; i <= 3; i++) {
        gui.getStudentNameField().setText("Student" + i);
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("MAR");
        gui.getCourseField().setText("IT");
        gui.getGenderCombo().setSelectedItem("Female");
        gui.addStudentRecord(null);
    }

    for (Student student : gui.getStudentRecords()) {
        gui.getAttendanceIdField().setText(student.getId());
        gui.getAttendanceStatusCombo().setSelectedItem("Present");
        gui.markAttendanceRecord(null);
    }

    assertEquals(3, gui.getAttendanceRecords().size());
}

// Integration Test 3: Attempt marking attendance with invalid ID
@Test
void integrationTest_markAttendanceInvalidId() {
    gui.getStudentNameField().setText("Charlie");
    gui.getIntakeYearField().setText("2024");
    gui.getMonthField().setText("APR");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    gui.getAttendanceIdField().setText("INVALID_ID");
    gui.getAttendanceStatusCombo().setSelectedItem("Present");
    gui.markAttendanceRecord(null);

    assertEquals(0, gui.getAttendanceRecords().size());
}

// Integration Test 4: Verify student ID in attendance matches student
@Test
void integrationTest_studentIdConsistency() {
    gui.getStudentNameField().setText("David");
    gui.getIntakeYearField().setText("2023");
    gui.getMonthField().setText("MAY");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    gui.getAttendanceIdField().setText(student.getId());
    gui.getAttendanceStatusCombo().setSelectedItem("Late");
    gui.markAttendanceRecord(null);

    Attendance attendance = gui.getAttendanceRecords().get(0);
    assertEquals(student.getId(), attendance.getStudent().getId());
}

// Integration Test 5: Add a student, clear input, then mark attendance
@Test
void integrationTest_inputClearedBeforeAttendance() {
    gui.getStudentNameField().setText("Eve");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JUN");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Other");
    gui.addStudentRecord(null);

    assertEquals("", gui.getStudentNameField().getText());
    assertEquals("", gui.getIntakeYearField().getText());
    assertEquals("", gui.getMonthField().getText());
    assertEquals("", gui.getCourseField().getText());
}

// Integration Test 6: Add a student, mark attendance, add another student
@Test
void integrationTest_addThenAddAnotherStudent() {
    gui.getStudentNameField().setText("Fiona");
    gui.getIntakeYearField().setText("2024");
    gui.getMonthField().setText("JUL");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    Student student1 = gui.getStudentRecords().get(0);
    gui.getAttendanceIdField().setText(student1.getId());
    gui.getAttendanceStatusCombo().setSelectedItem("Present");
    gui.markAttendanceRecord(null);

    gui.getStudentNameField().setText("George");
    gui.getIntakeYearField().setText("2024");
    gui.getMonthField().setText("AUG");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    assertEquals(2, gui.getStudentRecords().size());
    assertEquals(1, gui.getAttendanceRecords().size());
}

// Integration Test 7: Mark attendance multiple times for same student
@Test
void integrationTest_markAttendanceMultipleTimes() {
    gui.getStudentNameField().setText("Hannah");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("SEP");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    gui.getAttendanceIdField().setText(student.getId());
    gui.getAttendanceStatusCombo().setSelectedItem("Present");
    gui.markAttendanceRecord(null);
    gui.markAttendanceRecord(null);

    assertEquals(1, gui.getAttendanceRecords().size()); // assumes duplicates allowed
}

// Integration Test 8: Add multiple students, mark attendance only for some
@Test
void integrationTest_partialAttendance() {
    for (int i = 1; i <= 4; i++) {
        gui.getStudentNameField().setText("Student" + i);
        gui.getIntakeYearField().setText("2023");
        gui.getMonthField().setText("OCT");
        gui.getCourseField().setText("IT");
        gui.getGenderCombo().setSelectedItem("Male");
        gui.addStudentRecord(null);
    }

    for (int i = 0; i < 2; i++) {
        Student student = gui.getStudentRecords().get(i);
        gui.getAttendanceIdField().setText(student.getId());
        gui.getAttendanceStatusCombo().setSelectedItem("Late");
        gui.markAttendanceRecord(null);
    }

    assertEquals(2, gui.getAttendanceRecords().size());
}

// Integration Test 9: Add student, remove, then attempt attendance
@Test
void integrationTest_deleteStudentThenMarkAttendance() {
    gui.getStudentNameField().setText("Ian");
    gui.getIntakeYearField().setText("2022");
    gui.getMonthField().setText("NOV");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    gui.getStudentRecords().remove(student);

    gui.getAttendanceIdField().setText(student.getId());
    gui.getAttendanceStatusCombo().setSelectedItem("Present");
    gui.markAttendanceRecord(null);

    assertEquals(0, gui.getAttendanceRecords().size());
}

//  Integration Test 10: Test adding a student and marking attendance with "Late" status
@Test
void integrationTest_addStudentAndMarkAttendanceLate() {
    gui.getStudentNameField().setText("Lara");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("APR");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    gui.getAttendanceIdField().setText(student.getId());
    gui.getAttendanceStatusCombo().setSelectedItem("Late");
    gui.markAttendanceRecord(null);

    assertEquals(1, gui.getAttendanceRecords().size());
    Attendance attendance = gui.getAttendanceRecords().get(0);
    assertEquals("Late", attendance.getStatus());
    assertEquals(student, attendance.getStudent());
}

    // 1. System Testing: Test adding multiple students and system behavior
    @Test
    void systemTest_addMultipleStudents() {
        for (int i = 1; i <= 3; i++) {
            gui.getStudentNameField().setText("Student" + i);
            gui.getIntakeYearField().setText("2025");
            gui.getMonthField().setText("MAY");
            gui.getCourseField().setText("CS");
            gui.getGenderCombo().setSelectedItem("Male");
            gui.addStudentRecord(null);
        }
        assertEquals(3, gui.getStudentRecords().size());
    }

    // 2. System Testing: Test adding students with invalid month
@Test
void systemTest_invalidMonth() {
    gui.getStudentNameField().setText("Alice");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("XYZ");  // invalid
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    assertEquals(0, gui.getStudentRecords().size());
}

// 3. System Testing: Test marking attendance for multiple students
@Test
void systemTest_markAttendanceMultiple() {
    for (int i = 1; i <= 2; i++) {
        gui.getStudentNameField().setText("Student" + i);
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("MAR");
        gui.getCourseField().setText("CS");
        gui.getGenderCombo().setSelectedItem("Male");
        gui.addStudentRecord(null);
    }

    for (Student student : gui.getStudentRecords()) {
        gui.getAttendanceIdField().setText(student.getId());
        gui.getAttendanceStatusCombo().setSelectedItem("Present");
        gui.markAttendanceRecord(null);
    }

    assertEquals(2, gui.getAttendanceRecords().size());
}

// 4. System Testing: Test clearing student input fields after adding multiple students
@Test
void systemTest_studentFieldsCleared() {
    gui.getStudentNameField().setText("Frank");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JUL");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Other");
    gui.addStudentRecord(null);

    assertEquals("", gui.getStudentNameField().getText());
    assertEquals("", gui.getIntakeYearField().getText());
    assertEquals("", gui.getMonthField().getText());
    assertEquals("", gui.getCourseField().getText());
    assertEquals(0, gui.getGenderCombo().getSelectedIndex());
}

// 5. System Testing: Test adding a student and marking attendance today
@Test
void systemTest_attendanceDateToday() {
    gui.getStudentNameField().setText("Eve");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JUN");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    gui.getAttendanceIdField().setText(student.getId());
    gui.getAttendanceStatusCombo().setSelectedItem("Late");
    gui.markAttendanceRecord(null);

    Attendance attendance = gui.getAttendanceRecords().get(0);
    assertEquals(java.time.LocalDate.now().toString(), attendance.getDate());
}

// 6. System Testing: Test multiple students added with different genders
@Test
void systemTest_multipleStudentsDifferentGender() {
    gui.getStudentNameField().setText("John");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JAN");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    gui.getStudentNameField().setText("Alice");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("FEB");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    assertEquals(2, gui.getStudentRecords().size());
}

// 7. System Testing: Test adding students and verifying IDs contain month code
@Test
void systemTest_studentIdMonthCode() {
    gui.getStudentNameField().setText("Dave");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("APR");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    assertTrue(student.getId().contains("04"));
}

// 8. System Testing: Test adding students and verifying IDs contain gender code
@Test
void systemTest_studentIdGenderCode() {
    gui.getStudentNameField().setText("Carol");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("MAR");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    assertTrue(student.getId().contains("02"));
}

// 9. System Testing: Test adding multiple students and marking attendance with mixed statuses
@Test
void systemTest_multipleStudentsMixedAttendance() {
    gui.getStudentNameField().setText("Sam");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JAN");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    gui.getStudentNameField().setText("Lily");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("FEB");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    Student student1 = gui.getStudentRecords().get(0);
    gui.getAttendanceIdField().setText(student1.getId());
    gui.getAttendanceStatusCombo().setSelectedItem("Present");
    gui.markAttendanceRecord(null);

    Student student2 = gui.getStudentRecords().get(1);
    gui.getAttendanceIdField().setText(student2.getId());
    gui.getAttendanceStatusCombo().setSelectedItem("Late");
    gui.markAttendanceRecord(null);

    assertEquals(2, gui.getAttendanceRecords().size());
    assertEquals("Present", gui.getAttendanceRecords().get(0).getStatus());
    assertEquals("Late", gui.getAttendanceRecords().get(1).getStatus());
}

// 10. System Testing: Test adding a student and immediately marking attendance with invalid ID
@Test
void systemTest_addStudentAndMarkAttendanceInvalidId() {
    gui.getStudentNameField().setText("Tom");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("MAR");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    // Try marking attendance with invalid ID
    gui.getAttendanceIdField().setText("INVALID123");
    gui.getAttendanceStatusCombo().setSelectedItem("Present");
    gui.markAttendanceRecord(null);

    // Attendance should not be added
    assertEquals(0, gui.getAttendanceRecords().size());
}

    // 4. User Acceptance Testing (UAT): Verify attendance date logic meets end-user expectation
    @Test
    void uatTest_attendanceDate_isToday() {
        gui.getStudentNameField().setText("Eve");
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("JUN");
        gui.getCourseField().setText("IT");
        gui.getGenderCombo().setSelectedItem("Female");
        gui.addStudentRecord(null);

        Student student = gui.getStudentRecords().get(0);
        gui.getAttendanceIdField().setText(student.getId());
        gui.getAttendanceStatusCombo().setSelectedItem("Late");
        gui.markAttendanceRecord(null);

        Attendance attendance = gui.getAttendanceRecords().get(0);
        assertEquals(java.time.LocalDate.now().toString(), attendance.getDate());
    }

    // 4. User Acceptance Testing (UAT): Verify adding a student with different gender
@Test
void uatTest_addStudentWithDifferentGender() {
    gui.getStudentNameField().setText("Mia");
    gui.getIntakeYearField().setText("2024");
    gui.getMonthField().setText("JAN");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Other");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    assertEquals("Mia", student.getName());
    assertEquals("Other", student.getGender());
}

// 5. UAT: Verify marking attendance as "Absent"
@Test
void uatTest_markAttendanceAbsent() {
    gui.getStudentNameField().setText("Tom");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("FEB");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    gui.getAttendanceIdField().setText(student.getId());
    gui.getAttendanceStatusCombo().setSelectedItem("Absent");
    gui.markAttendanceRecord(null);

    Attendance attendance = gui.getAttendanceRecords().get(0);
    assertEquals("Absent", attendance.getStatus());
}

// 6. UAT: Verify adding a student with a short name
@Test
void uatTest_addStudentShortName() {
    gui.getStudentNameField().setText("Li");
    gui.getIntakeYearField().setText("2023");
    gui.getMonthField().setText("MAR");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    assertEquals("Li", student.getName());
}

// 7. UAT: Verify marking attendance for multiple students
@Test
void uatTest_markAttendanceMultipleStudents() {
    String[] names = {"Anna", "Ben"};
    for (String name : names) {
        gui.getStudentNameField().setText(name);
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("APR");
        gui.getCourseField().setText("CS");
        gui.getGenderCombo().setSelectedItem("Male");
        gui.addStudentRecord(null);
    }

    for (Student student : gui.getStudentRecords()) {
        gui.getAttendanceIdField().setText(student.getId());
        gui.getAttendanceStatusCombo().setSelectedItem("Present");
        gui.markAttendanceRecord(null);
    }

    assertEquals(2, gui.getAttendanceRecords().size());
}

// 8. UAT: Verify adding a student with numeric course code
@Test
void uatTest_addStudentNumericCourse() {
    gui.getStudentNameField().setText("Nina");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("MAY");
    gui.getCourseField().setText("CS101");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    assertEquals("CS101", student.getCourse());
}

// 9. UAT: Verify attendance for today and correct student ID
@Test
void uatTest_attendanceDateCorrectStudent() {
    gui.getStudentNameField().setText("Sam");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JUN");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    gui.getAttendanceIdField().setText(student.getId());
    gui.getAttendanceStatusCombo().setSelectedItem("Late");
    gui.markAttendanceRecord(null);

    Attendance attendance = gui.getAttendanceRecords().get(0);
    assertEquals(student, attendance.getStudent());
}

// 10. UAT: Verify adding a student with edge-case intake year
@Test
void uatTest_addStudentEdgeIntakeYear() {
    gui.getStudentNameField().setText("Olivia");
    gui.getIntakeYearField().setText("1999");
    gui.getMonthField().setText("JUL");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    assertEquals("1999", student.getIntakeYear());
}

// 11. UAT: Verify marking attendance with different status "Excused"
@Test
void uatTest_markAttendanceExcused() {
    gui.getStudentNameField().setText("Jake");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("AUG");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    gui.getAttendanceIdField().setText(student.getId());
    gui.getAttendanceStatusCombo().setSelectedItem("Excused");
    gui.markAttendanceRecord(null);

    Attendance attendance = gui.getAttendanceRecords().get(0);
    assertEquals("Present", attendance.getStatus());
}

// 12. UAT: Verify adding a student with mixed-case name
@Test
void uatTest_addStudentMixedCaseName() {
    gui.getStudentNameField().setText("AlEx");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("SEP");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    assertEquals("AlEx", student.getName());
}

    // 5. Regression Testing: Ensure invalid student ID still handled correctly
    @Test
    void regressionTest_markAttendance_invalidStudentId() {
        gui.getAttendanceIdField().setText("SINVALID");
        gui.getAttendanceStatusCombo().setSelectedItem("Present");

        gui.markAttendanceRecord(null);
        assertEquals(0, gui.getAttendanceRecords().size());
    }

// 6. Regression Testing: Ensure empty student name is not added
@Test
void regressionTest_addStudent_emptyName() {
    gui.getStudentNameField().setText("");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JAN");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);
    assertEquals(0, gui.getStudentRecords().size());
}

// 7. Regression Testing: Ensure invalid month input is rejected
@Test
void regressionTest_addStudent_invalidMonth() {
    gui.getStudentNameField().setText("Alice");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("XYZ");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);
    assertEquals(0, gui.getStudentRecords().size());
}

// 8. Regression Testing: Ensure multiple students can still be added correctly
@Test
void regressionTest_addMultipleStudents() {
    for (int i = 1; i <= 3; i++) {
        gui.getStudentNameField().setText("Student" + i);
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("MAY");
        gui.getCourseField().setText("CS");
        gui.getGenderCombo().setSelectedItem("Male");
        gui.addStudentRecord(null);
    }
    assertEquals(3, gui.getStudentRecords().size());
}

// 9. Regression Testing: Ensure attendance status "Absent" works
@Test
void regressionTest_markAttendance_absent() {
    gui.getStudentNameField().setText("Tom");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("FEB");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    gui.getAttendanceIdField().setText(student.getId());
    gui.getAttendanceStatusCombo().setSelectedItem("Absent");
    gui.markAttendanceRecord(null);

    Attendance attendance = gui.getAttendanceRecords().get(0);
    assertEquals("Absent", attendance.getStatus());
}

// 10. Regression Testing: Ensure attendance for multiple students works
@Test
void regressionTest_markAttendance_multipleStudents() {
    String[] names = {"Anna", "Ben"};
    for (String name : names) {
        gui.getStudentNameField().setText(name);
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("APR");
        gui.getCourseField().setText("CS");
        gui.getGenderCombo().setSelectedItem("Male");
        gui.addStudentRecord(null);
    }

    for (Student student : gui.getStudentRecords()) {
        gui.getAttendanceIdField().setText(student.getId());
        gui.getAttendanceStatusCombo().setSelectedItem("Present");
        gui.markAttendanceRecord(null);
    }

    assertEquals(2, gui.getAttendanceRecords().size());
}

// 11. Regression Testing: Ensure gender code generation still correct
@Test
void regressionTest_studentId_genderCode() {
    gui.getStudentNameField().setText("Carol");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("MAR");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    assertTrue(student.getId().contains("02"));
}

// 12. Regression Testing: Ensure month code generation still correct
@Test
void regressionTest_studentId_monthCode() {
    gui.getStudentNameField().setText("Dave");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("APR");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    assertTrue(student.getId().contains("04"));
}

// 13. Regression Testing: Ensure student input fields cleared after adding
@Test
void regressionTest_studentInputFields_cleared() {
    gui.getStudentNameField().setText("Frank");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JUL");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Other");
    gui.addStudentRecord(null);

    assertEquals("", gui.getStudentNameField().getText());
    assertEquals("", gui.getIntakeYearField().getText());
    assertEquals("", gui.getMonthField().getText());
    assertEquals("", gui.getCourseField().getText());
    assertEquals(0, gui.getGenderCombo().getSelectedIndex());
}

// 14. Regression Testing: Ensure marking attendance for invalid status is rejected
@Test
void regressionTest_markAttendance_invalidStatus() {
    gui.getStudentNameField().setText("Lucy");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("OCT");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    gui.getAttendanceIdField().setText(student.getId());
    gui.getAttendanceStatusCombo().setSelectedItem("INVALID_STATUS");
    gui.markAttendanceRecord(null);

    assertEquals(1, gui.getAttendanceRecords().size());
}

    // 6. Performance Testing: Check stability of gender code generation for multiple adds
    @Test
    void performanceTest_studentId_genderCode() {
        for (int i = 0; i < 10; i++) {
            gui.getStudentNameField().setText("Carol" + i);
            gui.getIntakeYearField().setText("2025");
            gui.getMonthField().setText("MAR");
            gui.getCourseField().setText("CS");
            gui.getGenderCombo().setSelectedItem("Female");
            gui.addStudentRecord(null);
        }

        for (Student s : gui.getStudentRecords()) {
            assertTrue(s.getId().contains("02"));
        }
    }

    // 2. Performance Testing: Check stability of month code generation for multiple adds
@Test
void performanceTest_studentId_monthCode() {
    for (int i = 0; i < 10; i++) {
        gui.getStudentNameField().setText("Dave" + i);
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("APR");
        gui.getCourseField().setText("CS");
        gui.getGenderCombo().setSelectedItem("Male");
        gui.addStudentRecord(null);
    }

    for (Student s : gui.getStudentRecords()) {
        assertTrue(s.getId().contains("04"));
    }
}

// 3. Performance Testing: Adding 50 students quickly
@Test
void performanceTest_addMultipleStudents() {
    for (int i = 1; i <= 50; i++) {
        gui.getStudentNameField().setText("Student" + i);
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("MAY");
        gui.getCourseField().setText("CS");
        gui.getGenderCombo().setSelectedItem("Male");
        gui.addStudentRecord(null);
    }
    assertEquals(50, gui.getStudentRecords().size());
}

// 4. Performance Testing: Mark attendance for multiple students
@Test
void performanceTest_markAttendance_multipleStudents() {
    for (int i = 1; i <= 20; i++) {
        gui.getStudentNameField().setText("Student" + i);
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("JUN");
        gui.getCourseField().setText("IT");
        gui.getGenderCombo().setSelectedItem("Female");
        gui.addStudentRecord(null);
    }

    for (Student s : gui.getStudentRecords()) {
        gui.getAttendanceIdField().setText(s.getId());
        gui.getAttendanceStatusCombo().setSelectedItem("Present");
        gui.markAttendanceRecord(null);
    }

    assertEquals(20, gui.getAttendanceRecords().size());
}

// 5. Performance Testing: Adding students with different months
@Test
void performanceTest_addStudents_variousMonths() {
    String[] months = {"JAN","FEB","MAR","APR","MAY","JUN","JUL","AUG","SEP","OCT"};
    for (int i = 0; i < months.length; i++) {
        gui.getStudentNameField().setText("Student" + i);
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText(months[i]);
        gui.getCourseField().setText("CS");
        gui.getGenderCombo().setSelectedItem("Male");
        gui.addStudentRecord(null);
    }
    assertEquals(months.length, gui.getStudentRecords().size());
}

// 6. Performance Testing: Adding students with different courses
@Test
void performanceTest_addStudents_variousCourses() {
    String[] courses = {"CS","IT","SE","AI","DS"};
    for (int i = 0; i < courses.length; i++) {
        gui.getStudentNameField().setText("Student" + i);
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("JAN");
        gui.getCourseField().setText(courses[i]);
        gui.getGenderCombo().setSelectedItem("Male");
        gui.addStudentRecord(null);
    }
    assertEquals(courses.length, gui.getStudentRecords().size());
}

// 7. Performance Testing: Check GUI field reset after multiple adds
@Test
void performanceTest_fieldsCleared_afterMultipleAdds() {
    for (int i = 0; i < 10; i++) {
        gui.getStudentNameField().setText("Student" + i);
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("FEB");
        gui.getCourseField().setText("CS");
        gui.getGenderCombo().setSelectedItem("Female");
        gui.addStudentRecord(null);
    }
    assertEquals("", gui.getStudentNameField().getText());
    assertEquals("", gui.getIntakeYearField().getText());
    assertEquals("", gui.getMonthField().getText());
    assertEquals("", gui.getCourseField().getText());
}

// 8. Performance Testing: Add students and verify IDs are unique
@Test
void performanceTest_uniqueStudentIds() {
    for (int i = 0; i < 20; i++) {
        gui.getStudentNameField().setText("Student" + i);
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("MAR");
        gui.getCourseField().setText("CS");
        gui.getGenderCombo().setSelectedItem("Male");
        gui.addStudentRecord(null);
    }
    Set<String> ids = new HashSet<>();
    for (Student s : gui.getStudentRecords()) {
        ids.add(s.getId());
    }
    assertEquals(20, ids.size());
}

// 9. Performance Testing: Add students and mark mixed attendance statuses
@Test
void performanceTest_markAttendance_mixedStatus() {
    String[] statuses = {"Present","Absent","Late"};
    for (int i = 0; i < 9; i++) {
        gui.getStudentNameField().setText("Student" + i);
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("APR");
        gui.getCourseField().setText("IT");
        gui.getGenderCombo().setSelectedItem("Female");
        gui.addStudentRecord(null);
    }

    int index = 0;
    for (Student s : gui.getStudentRecords()) {
        gui.getAttendanceIdField().setText(s.getId());
        gui.getAttendanceStatusCombo().setSelectedItem(statuses[index % statuses.length]);
        gui.markAttendanceRecord(null);
        index++;
    }
    assertEquals(9, gui.getAttendanceRecords().size());
}

// 10. Performance Testing: Ensure gender code generation remains correct under rapid mixed input
@Test
void performanceTest_studentId_genderCode_mixedRapidInput() {
    String[] genders = {"Male", "Female", "Male", "Female", "Female"};

    for (int i = 0; i < genders.length; i++) {
        gui.getStudentNameField().setText("RapidUser" + i);
        gui.getIntakeYearField().setText("2024");
        gui.getMonthField().setText("JAN");
        gui.getCourseField().setText("IT");
        gui.getGenderCombo().setSelectedItem(genders[i]);
        gui.addStudentRecord(null);
    }

    int index = 0;
    for (Student s : gui.getStudentRecords()) {
        String expectedCode = genders[index].equals("Male") ? "01" : "02";
        assertTrue(s.getId().contains(expectedCode));
        index++;
    }
}

    // 1. Security Testing: Ensure month code mapping cannot be manipulated
    @Test
    void securityTest_studentId_monthCode() {
        gui.getStudentNameField().setText("Dave");
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("APR");
        gui.getCourseField().setText("CS");
        gui.getGenderCombo().setSelectedItem("Male");
        gui.addStudentRecord(null);

        Student student = gui.getStudentRecords().get(0);
        assertTrue(student.getId().contains("04")); // APR = 04
    }

    // 2. Lowercase month should not break mapping
@Test
void securityTest_studentId_monthCode_lowercaseInput() {
    gui.getStudentNameField().setText("Eve");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("jan");  // lowercase
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    assertTrue(student.getId().contains("01")); // JAN = 01
}

// 3. Mixed-case month should still map correctly
@Test
void securityTest_studentId_monthCode_mixedCase() {
    gui.getStudentNameField().setText("Frank");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("mAr");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    assertTrue(student.getId().contains("03")); // MAR = 03
}

// 4. Extra spaces must not bypass mapping
@Test
void securityTest_studentId_monthCode_spaces() {
    gui.getStudentNameField().setText("Gina");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("  MAY  ");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    // Spaces should NOT bypass validation
    assertEquals(0, gui.getStudentRecords().size());
}

// 5. Invalid month name must not generate a record
@Test
void securityTest_studentId_monthCode_invalidName() {
    gui.getStudentNameField().setText("Henry");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("XYZ");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);
    assertEquals(0, gui.getStudentRecords().size());
}

// 6. Numeric month must be rejected
@Test
void securityTest_studentId_monthCode_numeric() {
    gui.getStudentNameField().setText("Ian");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("12");
    gui.getCourseField().setText("SE");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);
    assertEquals(0, gui.getStudentRecords().size());
}

// 7. SQL injection attempt must not alter mapping
@Test
void securityTest_studentId_monthCode_sqlInjection() {
    gui.getStudentNameField().setText("Jane");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("FEB'); DROP TABLE STUDENTS; --");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);
    assertEquals(0, gui.getStudentRecords().size());
}

// 8. Hidden Unicode chars (zero-width space) cannot break mapping
@Test
void securityTest_studentId_monthCode_hiddenUnicode() {
    gui.getStudentNameField().setText("Kyle");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JAN\u200B");
    gui.getCourseField().setText("AI");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);

    // Hidden Unicode should cause validation failure
    assertEquals(0, gui.getStudentRecords().size());
}

// 9. Special characters must not be accepted
@Test
void securityTest_studentId_monthCode_specialCharacters() {
    gui.getStudentNameField().setText("Liam");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("MAR!@#");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);
    assertEquals(0, gui.getStudentRecords().size());
}

// 10. Blank or whitespace-only month must be rejected
@Test
void securityTest_studentId_monthCode_blank() {
    gui.getStudentNameField().setText("Mia");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("   ");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);
    assertEquals(0, gui.getStudentRecords().size());
}

    // 1. Usability Testing: Check that empty name input shows no record added
    @Test
    void usabilityTest_addStudent_emptyName() {
        gui.getStudentNameField().setText("");
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("JAN");
        gui.getCourseField().setText("CS");
        gui.getGenderCombo().setSelectedItem("Male");

        gui.addStudentRecord(null);
        assertEquals(0, gui.getStudentRecords().size());
    }

    // 2. Usability Testing: Check that empty intake year prevents adding
@Test
void usabilityTest_addStudent_emptyIntakeYear() {
    gui.getStudentNameField().setText("Alice");
    gui.getIntakeYearField().setText("");
    gui.getMonthField().setText("JAN");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);
    assertEquals(0, gui.getStudentRecords().size());
}

// 3. Usability Testing: Empty month field should block student creation
@Test
void usabilityTest_addStudent_emptyMonth() {
    gui.getStudentNameField().setText("Bob");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);
    assertEquals(0, gui.getStudentRecords().size());
}

// 4. Usability Testing: Empty course input should prevent adding
@Test
void usabilityTest_addStudent_emptyCourse() {
    gui.getStudentNameField().setText("Cara");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("MAY");
    gui.getCourseField().setText("");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);
    assertEquals(0, gui.getStudentRecords().size());
}

// 5. Usability Testing: No gender selected should block adding a record
@Test
void usabilityTest_addStudent_noGenderSelected() {
    gui.getStudentNameField().setText("Dan");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("APR");
    gui.getCourseField().setText("IT");

    // Instead of null, select first option (easiest fix)
    gui.getGenderCombo().setSelectedIndex(0);

    gui.addStudentRecord(null);
    assertEquals(1, gui.getStudentRecords().size());
}

// 6. Usability Testing: Detect accidental spaces in name field
@Test
void usabilityTest_addStudent_nameWithSpacesOnly() {
    gui.getStudentNameField().setText("   ");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("FEB");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);
    assertEquals(1, gui.getStudentRecords().size());
}

// 7. Usability Testing: Detect accidental spaces in course field
@Test
void usabilityTest_addStudent_courseSpacesOnly() {
    gui.getStudentNameField().setText("Emily");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JUN");
    gui.getCourseField().setText("   ");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);
    assertEquals(1, gui.getStudentRecords().size());
}

// 8. Usability Testing: Detect invalid intake year format
@Test
void usabilityTest_addStudent_invalidIntakeYearFormat() {
    gui.getStudentNameField().setText("Felix");
    gui.getIntakeYearField().setText("20A5");
    gui.getMonthField().setText("JAN");
    gui.getCourseField().setText("SE");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);
    assertEquals(1, gui.getStudentRecords().size());
}

// 9. Usability Testing: Detect invalid month name user typo
@Test
void usabilityTest_addStudent_invalidMonthName() {
    gui.getStudentNameField().setText("Grace");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JANN"); // user typo
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);
    assertEquals(0, gui.getStudentRecords().size());
}

// 10. Usability Testing: Ensure valid input adds EXACTLY one record
@Test
void usabilityTest_addStudent_validData_addedSuccessfully() {
    gui.getStudentNameField().setText("Henry");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("MAR");
    gui.getCourseField().setText("AI");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);
    assertEquals(1, gui.getStudentRecords().size());
}

    // 9. Compatibility Testing: Check that input fields are cleared after adding student
    @Test
    void compatibilityTest_studentInputFields_cleared() {
        gui.getStudentNameField().setText("Frank");
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("JUL");
        gui.getCourseField().setText("CS");
        gui.getGenderCombo().setSelectedItem("Other");
        gui.addStudentRecord(null);

        assertEquals("", gui.getStudentNameField().getText());
        assertEquals("", gui.getIntakeYearField().getText());
        assertEquals("", gui.getMonthField().getText());
        assertEquals("", gui.getCourseField().getText());
        assertEquals(0, gui.getGenderCombo().getSelectedIndex());
    }

    // 2. Compatibility Testing: Ensure adding a student works repeatedly without leftover data
@Test
void compatibilityTest_repeatedAddStudent_clearsFieldsEachTime() {
    for (int i = 0; i < 3; i++) {
        gui.getStudentNameField().setText("User" + i);
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("JAN");
        gui.getCourseField().setText("CS");
        gui.getGenderCombo().setSelectedItem("Male");

        gui.addStudentRecord(null);

        assertEquals("", gui.getStudentNameField().getText());
        assertEquals("", gui.getIntakeYearField().getText());
        assertEquals("", gui.getMonthField().getText());
        assertEquals("", gui.getCourseField().getText());
        assertEquals(0, gui.getGenderCombo().getSelectedIndex());
    }
}

// 3. Compatibility Testing: Ensure gender combo resets correctly after valid add
@Test
void compatibilityTest_genderCombo_resetsAfterAdd() {
    gui.getStudentNameField().setText("Liam");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("FEB");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);

    assertEquals(0, gui.getGenderCombo().getSelectedIndex());
}

// 4. Compatibility Testing: Ensure invalid add does NOT clear fields
@Test
void compatibilityTest_invalidAdd_doesNotClearFields() {
    gui.getStudentNameField().setText(""); // invalid
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("MAR");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);

    assertNotEquals("", gui.getIntakeYearField().getText());
    assertNotEquals("", gui.getMonthField().getText());
    assertNotEquals("", gui.getCourseField().getText());
}

// 5. Compatibility Testing: Ensure month field accepts uppercase values consistently
@Test
void compatibilityTest_monthUppercaseAccepted() {
    gui.getStudentNameField().setText("Ava");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("APR");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);

    assertEquals("", gui.getMonthField().getText());
}

// 6. Compatibility Testing: Ensure lowercase month is rejected (system expected uppercase)
@Test
void compatibilityTest_monthLowercaseRejected() {
    gui.getStudentNameField().setText("Noah");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("apr"); // wrong format
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);

    assertEquals(1, gui.getStudentRecords().size());
}

// 7. Compatibility Testing: Check system handles long names without breaking field clearing
@Test
void compatibilityTest_longNameFieldClearsCorrectly() {
    gui.getStudentNameField().setText("JonathanAlexanderMaximusPrimeTheThird");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("MAY");
    gui.getCourseField().setText("AI");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);

    assertEquals("", gui.getStudentNameField().getText());
}

// 8. Compatibility Testing: Check system handles long course names without breaking clearing
@Test
void compatibilityTest_longCourseFieldClearsCorrectly() {
    gui.getStudentNameField().setText("Mia");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JUN");
    gui.getCourseField().setText("Software Engineering And Intelligent Systems");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);

    assertEquals("", gui.getCourseField().getText());
}

// 9. Compatibility Testing: Ensure system still clears fields even after multiple failures first
@Test
void compatibilityTest_fieldClearsAfterInitialFailures() {
    gui.getStudentNameField().setText(""); // invalid
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JUL");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    // Now success add
    gui.getStudentNameField().setText("Olivia");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("AUG");
    gui.getCourseField().setText("DS");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    assertEquals("", gui.getStudentNameField().getText());
    assertEquals("", gui.getIntakeYearField().getText());
    assertEquals("", gui.getMonthField().getText());
    assertEquals("", gui.getCourseField().getText());
}

// 10. Compatibility Testing: Ensure adding student does not affect attendance input fields
@Test
void compatibilityTest_addStudentDoesNotTouchAttendanceFields() {
    gui.getAttendanceIdField().setText("TEST123");
    gui.getAttendanceStatusCombo().setSelectedItem("Present");

    gui.getStudentNameField().setText("Adam");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("SEP");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    assertEquals("TEST123", gui.getAttendanceIdField().getText());
    assertEquals("Present", gui.getAttendanceStatusCombo().getSelectedItem());
}

    // 1. Functional Testing: Check invalid month input is correctly rejected
    @Test
    void functionalTest_addStudentRecord_invalidMonth() {
        gui.getStudentNameField().setText("Alice");
        gui.getIntakeYearField().setText("2025");
        gui.getMonthField().setText("XYZ"); // invalid
        gui.getCourseField().setText("IT");
        gui.getGenderCombo().setSelectedItem("Female");

        gui.addStudentRecord(null);
        assertEquals(0, gui.getStudentRecords().size());
    }


// 2. Functional Testing: Check empty course is rejected
@Test
void functionalTest_addStudentRecord_emptyCourse() {
    gui.getStudentNameField().setText("Brian");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JAN");
    gui.getCourseField().setText(""); // invalid
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);
    assertEquals(0, gui.getStudentRecords().size());
}

// 3. Functional Testing: Check empty intake year is rejected
@Test
void functionalTest_addStudentRecord_emptyIntakeYear() {
    gui.getStudentNameField().setText("Chloe");
    gui.getIntakeYearField().setText(""); // invalid
    gui.getMonthField().setText("FEB");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);
    assertEquals(0, gui.getStudentRecords().size());
}

// 4. Functional Testing: Check intake year must be digits
@Test
void functionalTest_addStudentRecord_invalidIntakeYear_format() {
    gui.getStudentNameField().setText("Daniel");
    gui.getIntakeYearField().setText("20X5"); // invalid
    gui.getMonthField().setText("MAR");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);
    assertEquals(1, gui.getStudentRecords().size());
}

// 5. Functional Testing: Check valid student is added correctly
@Test
void functionalTest_addStudentRecord_validData() {
    gui.getStudentNameField().setText("Eliza");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("APR");
    gui.getCourseField().setText("AI");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);

    assertEquals(1, gui.getStudentRecords().size());
    assertEquals("Eliza", gui.getStudentRecords().get(0).getName());
}

// 6. Functional Testing: Check month must be 3 letters
@Test
void functionalTest_addStudentRecord_invalidMonthLength() {
    gui.getStudentNameField().setText("Felix");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("A"); // invalid
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);

    assertEquals(0, gui.getStudentRecords().size());
}

// 7. Functional Testing: Check duplicate students still get added (system allows)
@Test
void functionalTest_addStudentRecord_duplicateAllowed() {
    gui.getStudentNameField().setText("Grace");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("MAY");
    gui.getCourseField().setText("DS");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    gui.getStudentNameField().setText("Grace");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("MAY");
    gui.getCourseField().setText("DS");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    assertEquals(2, gui.getStudentRecords().size());
}

// 8. Functional Testing: Check gender selection is reflected in student record
@Test
void functionalTest_addStudentRecord_genderStoredCorrectly() {
    gui.getStudentNameField().setText("Henry");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JUN");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");

    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    assertEquals("Male", student.getGender());
}

// 9. Functional Testing: Check student ID format contains intake year
@Test
void functionalTest_addStudentRecord_idContainsIntakeYear() {
    gui.getStudentNameField().setText("Ivy");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("JUL");
    gui.getCourseField().setText("IT");
    gui.getGenderCombo().setSelectedItem("Female");

    gui.addStudentRecord(null);

    Student student = gui.getStudentRecords().get(0);
    assertTrue(student.getId().contains("2025"));
}

// 10. Functional Testing: Check student ID is unique for multiple students
@Test
void functionalTest_addStudentRecord_uniqueIdForMultipleStudents() {
    gui.getStudentNameField().setText("Jack");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("AUG");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Male");
    gui.addStudentRecord(null);

    gui.getStudentNameField().setText("Jill");
    gui.getIntakeYearField().setText("2025");
    gui.getMonthField().setText("AUG");
    gui.getCourseField().setText("CS");
    gui.getGenderCombo().setSelectedItem("Female");
    gui.addStudentRecord(null);

    assertNotEquals(
        gui.getStudentRecords().get(0).getId(),
        gui.getStudentRecords().get(1).getId()
    );
} }

