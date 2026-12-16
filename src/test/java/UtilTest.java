import org.example.util.Util;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UtilTest {
    @Test
    void testToTitleCase_mixedCase() {
        String input = "cOMpUtEr sCIeNcE aND mATH";
        String expected = "Computer Science And Math";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_singleWord() {
        String input = "sCIENCE";
        String expected = "Science";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_singleLetter() {
        String input = "a";
        String expected = "A";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_extraSpaces() {
        String input = "  yi   wANG  ";
        String expected = "Yi Wang";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_emptyString() {
        String input = "";
        String expected = "";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_nullString() {
        String input = null;
        String expected = null;
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }
}