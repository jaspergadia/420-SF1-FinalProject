import org.example.Course;
import org.example.Department;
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
}