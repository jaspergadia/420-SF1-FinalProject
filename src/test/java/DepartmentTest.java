import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {
    // Department name validation
    @Test
    void testIsDepartmentNameValid_validName() {
        String input = "Computer Science And Math";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_accentedLetters() {
        String input = "Mathématiques";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_containsDigit() {
        String input = "Science 2";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_containsSymbol() {
        String input = "Science!";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_emptyName() {
        String input = "";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_onlySpaces() {
        String input = "   ";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_nullName() {
        String input = null;
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    // Constructor
    @Test
    void testConstructor_validName() {
        int nextId = Department.getNextId();
        Department department = new Department("cOMPUTER sCIENCE");

        Assertions.assertEquals(String.format("D%02d", nextId), department.getDepartmentId());
        Assertions.assertEquals("Computer Science", department.getDepartmentName());
        Assertions.assertEquals(nextId + 1, Department.getNextId());
    }

    @Test
    void testConstructor_invalidName() {
        int nextId = Department.getNextId();
        Department department = new Department("Science 2");

        Assertions.assertNull(department.getDepartmentId());
        Assertions.assertNull(department.getDepartmentName());
        Assertions.assertEquals(nextId, Department.getNextId());
    }

    // Setter
    @Test
    void testSetDepartmentName_validName() {
        Department department = new Department("Science");
        String input = "cOMPUTER sCIENCE";
        String expected = "Computer Science";

        department.setDepartmentName(input);
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetDepartmentName_invalidName() {
        Department department = new Department("Science");
        String input = "Science 2";
        String expected = "Science";

        department.setDepartmentName(input);
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }
}