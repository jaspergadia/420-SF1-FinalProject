import org.example.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StudentTest {
    // Constructor
    @Test
    void testConstructor() {
        int nextId = Student.getNextId();
        Address address = new Address(123, "Main Street", "Montreal", Province.QC, "H1A2B3");
        Department department = new Department("Computer Science");
        Student student = new Student("aLEX mORGAN", Gender.MALE, address, department);

        Assertions.assertEquals(String.format("S%06d", nextId), student.getStudentId());
        Assertions.assertEquals("Alex Morgan", student.getStudentName());
        Assertions.assertEquals(Gender.MALE, student.getGender());
        Assertions.assertEquals(address, student.getAddress());
        Assertions.assertEquals(department, student.getDepartment());
        Assertions.assertTrue(student.getRegisteredCourses().isEmpty());
        Assertions.assertEquals(nextId + 1, Student.getNextId());
    }

    @Test
    void testConstructor_automaticId() {
        int nextId = Student.getNextId();
        Department department = new Department("Science");
        Student student1 = new Student("Alex Morgan", Gender.MALE, null, department);
        Student student2 = new Student("Emma Lee", Gender.FEMALE, null, department);

        Assertions.assertEquals(String.format("S%06d", nextId), student1.getStudentId());
        Assertions.assertEquals(String.format("S%06d", nextId + 1), student2.getStudentId());
    }

    // Setter
    @Test
    void testSetStudentName() {
        Student student = new Student("Alex Morgan", Gender.MALE, null, new Department("Science"));
        String input = "aLEX mARSHALL";
        String expected = "Alex Marshall";

        student.setStudentName(input);
        String result = student.getStudentName();

        Assertions.assertEquals(expected, result);
    }

    // Simplified string
    @Test
    void testToSimplifiedString() {
        Student student = new Student("Alex Morgan", Gender.MALE, null, new Department("Science"));
        String expected = String.format("Student{studentId='%s', studentName='Alex Morgan', departmentName='Science'}",
                student.getStudentId());
        String result = student.toSimplifiedString();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToSimplifiedString_nullDepartment() {
        Student student = new Student("Alex Morgan", Gender.MALE, null, null);
        String expected = String.format("Student{studentId='%s', studentName='Alex Morgan', departmentName='null'}",
                student.getStudentId());
        String result = student.toSimplifiedString();

        Assertions.assertEquals(expected, result);
    }

    // Equality
    @Test
    void testEquals_sameId() {
        Department department = new Department("Science");
        Student student1 = new Student("Alex Morgan", Gender.MALE, null, department);
        Student student2 = new Student("Alex Morgan", Gender.MALE, null, department);
        student2.setStudentId(student1.getStudentId());

        boolean expected = true;
        boolean result = student1.equals(student2);

        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(student1.hashCode(), student2.hashCode());
    }

    @Test
    void testEquals_differentId() {
        Department department = new Department("Science");
        Student student1 = new Student("Alex Morgan", Gender.MALE, null, department);
        Student student2 = new Student("Alex Morgan", Gender.MALE, null, department);

        boolean expected = false;
        boolean result = student1.equals(student2);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testEquals_nullObject() {
        Student student = new Student("Alex Morgan", Gender.MALE, null, new Department("Science"));
        boolean expected = false;
        boolean result = student.equals(null);

        Assertions.assertEquals(expected, result);
    }

    // Course registration
    @Test
    void testRegisterCourse() {
        Department department = new Department("Science");
        Student student = new Student("Alex Morgan", Gender.MALE, null, department);
        Course course = new Course("Programming 1", 2.5, department);

        course.addAssignment("Assignment 1", 100.0);

        boolean expected = true;
        boolean result = student.registerCourse(course);

        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(course, student.getRegisteredCourses().get(0));
        Assertions.assertEquals(student, course.getRegisteredStudents().get(0));
        Assertions.assertNull(course.getAssignments().get(0).getScores().get(0));
        Assertions.assertNull(course.getFinalScores().get(0));
    }

    @Test
    void testRegisterCourse_duplicateCourse() {
        Department department = new Department("Science");
        Student student = new Student("Alex Morgan", Gender.MALE, null, department);
        Course course = new Course("Programming 1", 2.5, department);

        course.addAssignment("Assignment 1", 100.0);
        student.registerCourse(course);

        boolean expected = false;
        boolean result = student.registerCourse(course);

        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(1, student.getRegisteredCourses().size());
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
        Assertions.assertEquals(1, course.getFinalScores().size());
    }

    // Course dropping
    @Test
    void testDropCourse() {
        Department department = new Department("Science");
        Student student1 = new Student("Alex Morgan", Gender.MALE, null, department);
        Student student2 = new Student("Emma Lee", Gender.FEMALE, null, department);
        Course course = new Course("Programming 1", 2.5, department);

        course.addAssignment("Assignment 1", 100.0);
        student1.registerCourse(course);
        student2.registerCourse(course);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(0).getScores().set(1, 90);
        course.getFinalScores().set(0, 80);
        course.getFinalScores().set(1, 90);

        boolean expected = true;
        boolean result = student1.dropCourse(course);

        Assertions.assertEquals(expected, result);
        Assertions.assertTrue(student1.getRegisteredCourses().isEmpty());
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
        Assertions.assertEquals(student2, course.getRegisteredStudents().get(0));
        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
        Assertions.assertEquals(1, course.getFinalScores().size());
        Assertions.assertEquals(90, course.getAssignments().get(0).getScores().get(0));
        Assertions.assertEquals(90, course.getFinalScores().get(0));
    }

    @Test
    void testDropCourse_notRegistered() {
        Department department = new Department("Science");
        Student student = new Student("Alex Morgan", Gender.MALE, null, department);
        Course course = new Course("Programming 1", 2.5, department);

        boolean expected = false;
        boolean result = student.dropCourse(course);

        Assertions.assertEquals(expected, result);
        Assertions.assertTrue(student.getRegisteredCourses().isEmpty());
        Assertions.assertTrue(course.getRegisteredStudents().isEmpty());
    }

    // String representation
    @Test
    void testToString() {
        Department department = new Department("Science");
        Student student = new Student("Alex Morgan", Gender.MALE, null, department);
        Course course = new Course("Programming 1", 2.5, department);

        student.registerCourse(course);

        String expected = String.format(
                "Student{studentId='%s', studentName='Alex Morgan', gender=MALE, address=null, department=%s, registeredCourses=[Course{courseId='%s', courseName='Programming 1', departmentName='Science'}]}",
                student.getStudentId(), department, course.getCourseId());

        String result = student.toString();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToString_noRegisteredCourses() {
        Department department = new Department("Science");
        Student student = new Student("Alex Morgan", Gender.MALE, null, department);

        String expected = String.format(
                "Student{studentId='%s', studentName='Alex Morgan', gender=MALE, address=null, department=%s, registeredCourses=[]}",
                student.getStudentId(), department);

        String result = student.toString();

        Assertions.assertEquals(expected, result);
    }
}