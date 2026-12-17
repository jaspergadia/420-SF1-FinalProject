import org.example.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CourseTest {
    // Constructor
    @Test
    void testConstructor() {
        int nextId = Course.getNextId();
        Department department = new Department("Computer Science");
        Course course = new Course("pROGRAMMING 1", 2.5, department);

        Assertions.assertEquals(String.format("C-%s-%02d", department.getDepartmentId(), nextId), course.getCourseId());
        Assertions.assertEquals("Programming 1", course.getCourseName());
        Assertions.assertEquals(2.5, course.getCredits(), 0.0001);
        Assertions.assertEquals(department, course.getDepartment());
        Assertions.assertEquals(0, course.getAssignments().size());
        Assertions.assertEquals(0, course.getRegisteredStudents().size());
        Assertions.assertEquals(0, course.getFinalScores().size());
        Assertions.assertEquals(nextId + 1, Course.getNextId());
    }

    @Test
    void testConstructor_automaticId() {
        int nextId = Course.getNextId();
        Department department = new Department("Science");
        Course course1 = new Course("Programming 1", 2.5, department);
        Course course2 = new Course("Programming 2", 3.0, department);

        Assertions.assertEquals(String.format("C-%s-%02d", department.getDepartmentId(), nextId), course1.getCourseId());
        Assertions.assertEquals(String.format("C-%s-%02d", department.getDepartmentId(), nextId + 1), course2.getCourseId());
    }

    // Setter
    @Test
    void testSetCourseName() {
        Course course = new Course("Programming 1", 2.5, new Department("Science"));
        String input = "pROGRAMMING 2";
        String expected = "Programming 2";

        course.setCourseName(input);
        String result = course.getCourseName();

        Assertions.assertEquals(expected, result);
    }

    // Equality
    @Test
    void testEquals_sameId() {
        Department department = new Department("Science");
        Course course1 = new Course("Programming 1", 2.5, department);
        Course course2 = new Course("Programming 1", 2.5, department);
        course2.setCourseId(course1.getCourseId());

        boolean expected = true;
        boolean result = course1.equals(course2);

        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(course1.hashCode(), course2.hashCode());
    }

    @Test
    void testEquals_differentId() {
        Department department = new Department("Science");
        Course course1 = new Course("Programming 1", 2.5, department);
        Course course2 = new Course("Programming 1", 2.5, department);

        boolean expected = false;
        boolean result = course1.equals(course2);

        Assertions.assertEquals(expected, result);
    }

    // Assignment addition
    @Test
    void testAddAssignment() {
        Course course = new Course("Programming 1", 2.5, new Department("Science"));
        boolean expected = true;
        boolean result = course.addAssignment("Assignment 1", 20.0);

        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(1, course.getAssignments().size());
        Assertions.assertEquals("Assignment 1", course.getAssignments().get(0).getAssignmentName());
        Assertions.assertEquals(20.0, course.getAssignments().get(0).getWeight(), 0.0001);
        Assertions.assertEquals(0, course.getAssignments().get(0).getScores().size());
    }

    @Test
    void testAddAssignment_registeredStudents() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 2.5, department);
        Student student1 = new Student("Alex Morgan", Gender.MALE, null, department);
        Student student2 = new Student("Emma Lee", Gender.FEMALE, null, department);
        course.getRegisteredStudents().add(student1);
        course.getRegisteredStudents().add(student2);
        course.getFinalScores().add(80);
        course.getFinalScores().add(90);

        course.addAssignment("Assignment 1", 20.0);
        Assignment assignment = course.getAssignments().get(0);

        Assertions.assertEquals(2, assignment.getScores().size());
        Assertions.assertEquals(null, assignment.getScores().get(0));
        Assertions.assertEquals(null, assignment.getScores().get(1));
        Assertions.assertEquals(null, course.getFinalScores().get(0));
        Assertions.assertEquals(null, course.getFinalScores().get(1));
    }

    // Assignment weight validation
    @Test
    void testIsAssignmentWeightValid_validWeight() {
        Course course = new Course("Programming 1", 2.5, new Department("Science"));
        course.addAssignment("Assignment 1", 30.0);
        course.addAssignment("Exam 1", 70.0);
        boolean expected = true;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_below100() {
        Course course = new Course("Programming 1", 2.5, new Department("Science"));
        course.addAssignment("Assignment 1", 20.0);
        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_above100() {
        Course course = new Course("Programming 1", 2.5, new Department("Science"));
        course.addAssignment("Assignment 1", 60.0);
        course.addAssignment("Exam 1", 50.0);
        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_emptyAssignments() {
        Course course = new Course("Programming 1", 2.5, new Department("Science"));
        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    // Student registration
    @Test
    void testRegisterStudent() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 2.5, department);
        Student student = new Student("Alex Morgan", Gender.MALE, null, department);

        course.addAssignment("Assignment 1", 40.0);
        course.addAssignment("Exam 1", 60.0);

        boolean expected = true;
        boolean result = course.registerStudent(student);

        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
        Assertions.assertEquals(student, course.getRegisteredStudents().get(0));
        Assertions.assertNull(course.getAssignments().get(0).getScores().get(0));
        Assertions.assertNull(course.getAssignments().get(1).getScores().get(0));
        Assertions.assertNull(course.getFinalScores().get(0));
    }

    @Test
    void testRegisterStudent_duplicateStudent() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 2.5, department);
        Student student = new Student("Alex Morgan", Gender.MALE, null, department);

        course.addAssignment("Assignment 1", 100.0);
        course.registerStudent(student);

        boolean expected = false;
        boolean result = course.registerStudent(student);

        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
        Assertions.assertEquals(1, course.getFinalScores().size());
    }

    // Student weighted averages
    @Test
    void testCalcStudentsAverage() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 2.5, department);
        Student student1 = new Student("Alex Morgan", Gender.MALE, null, department);
        Student student2 = new Student("Emma Lee", Gender.FEMALE, null, department);

        course.addAssignment("Assignment 1", 30.0);
        course.addAssignment("Exam 1", 70.0);

        course.registerStudent(student1);
        course.registerStudent(student2);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);
        course.getAssignments().get(0).getScores().set(1, 90);
        course.getAssignments().get(1).getScores().set(1, 80);

        int[] expected = {87, 83};
        int[] result = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_rounding() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 2.5, department);
        Student student = new Student("Alex Morgan", Gender.MALE, null, department);

        course.addAssignment("Assignment 1", 50.0);
        course.addAssignment("Exam 1", 50.0);
        course.registerStudent(student);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 85);

        int[] expected = {83};
        int[] result = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_nullScore() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 2.5, department);
        Student student = new Student("Alex Morgan", Gender.MALE, null, department);

        course.addAssignment("Assignment 1", 100.0);
        course.registerStudent(student);

        int[] expected = {-1};
        int[] result = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_invalidWeight() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 2.5, department);
        Student student = new Student("Alex Morgan", Gender.MALE, null, department);

        course.addAssignment("Assignment 1", 50.0);
        course.registerStudent(student);

        course.getAssignments().get(0).getScores().set(0, 80);

        int[] expected = {-1};
        int[] result = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }

    // Score generation
    @Test
    void testGenerateScores() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 2.5, department);
        Student student1 = new Student("Alex Morgan", Gender.MALE, null, department);
        Student student2 = new Student("Emma Lee", Gender.FEMALE, null, department);

        course.addAssignment("Assignment 1", 30.0);
        course.addAssignment("Exam 1", 70.0);

        course.registerStudent(student1);
        course.registerStudent(student2);

        course.generateScores();

        for (Assignment assignment : course.getAssignments()) {
            Assertions.assertEquals(2, assignment.getScores().size());

            for (Integer score : assignment.getScores()) {
                Assertions.assertNotNull(score);
                Assertions.assertTrue(score >= 0 && score <= 100);
            }
        }

        Assertions.assertEquals(2, course.getFinalScores().size());

        for (int idx = 0; idx < course.getRegisteredStudents().size(); idx++) {
            int score1 = course.getAssignments().get(0).getScores().get(idx);
            int score2 = course.getAssignments().get(1).getScores().get(idx);

            int expected = (int) Math.round(score1 * 0.3 + score2 * 0.7);
            int result = course.getFinalScores().get(idx);

            Assertions.assertEquals(expected, result);
        }
    }

    @Test
    void testGenerateScores_invalidWeight() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 2.5, department);
        Student student = new Student("Alex Morgan", Gender.MALE, null, department);

        course.addAssignment("Assignment 1", 50.0);
        course.registerStudent(student);

        course.generateScores();

        Assertions.assertNotNull(course.getAssignments().get(0).getScores().get(0));
        Assertions.assertNull(course.getFinalScores().get(0));
    }

    @Test
    void testGenerateScores_noStudents() {
        Course course = new Course("Programming 1", 2.5, new Department("Science"));

        course.addAssignment("Assignment 1", 100.0);

        course.generateScores();

        Assertions.assertTrue(course.getAssignments().get(0).getScores().isEmpty());
        Assertions.assertTrue(course.getFinalScores().isEmpty());
    }

    // Scores table
    @Test
    void testGetScoresTable() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 2.5, department);
        Student student = new Student("Alex Morgan", Gender.MALE, null, department);

        course.addAssignment("Assignment 1", 30.0);
        course.addAssignment("Exam 1", 70.0);
        course.registerStudent(student);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);
        course.getFinalScores().set(0, 87);

        String expected = String.format("Course: Programming 1(%s)%n", course.getCourseId());
        expected += String.format("%25s%15s%15s%15s%n", "", "Assignment 1", "Exam 1", "Final Score");
        expected += String.format("%25s%15d%15d%15d%n", "Alex Morgan", 80, 90, 87);
        expected += String.format("%25s%15d%15d%n", "Average", 80, 90);

        String result = course.getScoresTable();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGetScoresTable_nullScores() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 2.5, department);
        Student student = new Student("Alex Morgan", Gender.MALE, null, department);

        course.addAssignment("Assignment 1", 100.0);
        course.registerStudent(student);

        String expected = String.format("Course: Programming 1(%s)%n", course.getCourseId());
        expected += String.format("%25s%15s%15s%n", "", "Assignment 1", "Final Score");
        expected += String.format("%25s%15s%15s%n", "Alex Morgan", "-", "-");
        expected += String.format("%25s%15s%n", "Average", "-");

        String result = course.getScoresTable();

        Assertions.assertEquals(expected, result);
    }

    // String representation
    @Test
    void testToSimplifiedString() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 2.5, department);

        String expected = String.format(
                "Course{courseId='%s', courseName='Programming 1', credits=2.5, departmentName='Science'}",
                course.getCourseId());

        String result = course.toSimplifiedString();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToString() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 2.5, department);
        Student student = new Student("Alex Morgan", Gender.MALE, null, department);

        course.addAssignment("Assignment 1", 100.0);
        course.registerStudent(student);

        String expected = String.format(
                "Course{courseId='%s', courseName='Programming 1', credits=2.5, departmentName='Science', assignments=%s, registeredStudents=[%s]}%nAssignment weight valid: true",
                course.getCourseId(), course.getAssignments(), student.toSimplifiedString());

        String result = course.toString();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToString_invalidWeight() {
        Department department = new Department("Science");
        Course course = new Course("Programming 1", 2.5, department);

        String expected = String.format(
                "Course{courseId='%s', courseName='Programming 1', credits=2.5, departmentName='Science', assignments=[], registeredStudents=[]}%nAssignment weight valid: false",
                course.getCourseId());

        String result = course.toString();

        Assertions.assertEquals(expected, result);
    }
}