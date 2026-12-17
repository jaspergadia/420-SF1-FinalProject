import org.example.Address;
import org.example.Department;
import org.example.Gender;
import org.example.Province;
import org.example.Student;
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
}