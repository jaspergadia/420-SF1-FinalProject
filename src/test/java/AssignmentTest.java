import org.example.Assignment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AssignmentTest {
    // Constructor
    @Test
    void testConstructor() {
        int nextId = Assignment.getNextId();
        Assignment assignment = new Assignment("Assignment 1", 20.0);

        Assertions.assertEquals(String.format("A%02d", nextId), assignment.getAssignmentId());
        Assertions.assertEquals("Assignment 1", assignment.getAssignmentName());
        Assertions.assertEquals(20.0, assignment.getWeight(), 0.0001);
        Assertions.assertEquals(0, assignment.getScores().size());
        Assertions.assertEquals(nextId + 1, Assignment.getNextId());
    }

    // Assignment average
    @Test
    void testCalcAssignmentAvg_validScores() {
        Assignment assignment = new Assignment("Assignment 1", 20.0);
        assignment.getScores().add(80);
        assignment.getScores().add(91);
        double expected = 85.5;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.0001);
    }

    @Test
    void testCalcAssignmentAvg_nullScore() {
        Assignment assignment = new Assignment("Assignment 1", 20.0);
        assignment.getScores().add(80);
        assignment.getScores().add(null);
        assignment.getScores().add(90);
        double expected = 85.0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.0001);
    }

    @Test
    void testCalcAssignmentAvg_emptyScores() {
        Assignment assignment = new Assignment("Assignment 1", 20.0);
        double expected = -1.0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.0001);
    }

    @Test
    void testCalcAssignmentAvg_allNullScores() {
        Assignment assignment = new Assignment("Assignment 1", 20.0);
        assignment.getScores().add(null);
        assignment.getScores().add(null);
        double expected = -1.0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.0001);
    }

    @Test
    void testCalcAssignmentAvg_zeroScore() {
        Assignment assignment = new Assignment("Assignment 1", 20.0);
        assignment.getScores().add(0);
        double expected = 0.0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.0001);
    }

    // Random score generation
    @Test
    void testGenerateRandomScore_validScores() {
        Assignment assignment = new Assignment("Assignment 1", 20.0);
        for (int i = 0; i < 20; i++) {
            assignment.getScores().add(null);
        }

        assignment.generateRandomScore();

        Assertions.assertEquals(20, assignment.getScores().size());

        for (Integer score : assignment.getScores()) {
            boolean expected = true;
            boolean result = score != null && score >= 0 && score <= 100;

            Assertions.assertEquals(expected, result);
        }
    }

    @Test
    void testGenerateRandomScore_emptyScores() {
        Assignment assignment = new Assignment("Assignment 1", 20.0);

        assignment.generateRandomScore();
        int expected = 0;
        int result = assignment.getScores().size();

        Assertions.assertEquals(expected, result);
    }

    // String conversion
    @Test
    void testToString() {
        Assignment assignment = new Assignment("Assignment 1", 20.0);
        String expected = String.format("Assignment{assignmentId='%s', assignmentName='Assignment 1', weight=20.0}",
                assignment.getAssignmentId());
        String result = assignment.toString();

        Assertions.assertEquals(expected, result);
    }
}