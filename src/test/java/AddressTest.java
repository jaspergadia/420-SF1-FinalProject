import org.example.Address;
import org.example.Province;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AddressTest {
    // Postal code validation
    @Test
    void testIsPostalCodeValid_validPostalCode() {
        String input = "H1A2B3";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_lowercaseLetters() {
        String input = "h1a2b3";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_shortPostalCode() {
        String input = "H1A2B";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_longPostalCode() {
        String input = "H1A2B34";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_invalidLetter() {
        String input = "11A2B3";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_invalidDigit() {
        String input = "HAA2B3";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_nullPostalCode() {
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(null);

        Assertions.assertEquals(expected, result);
    }

    // Constructor
    @Test
    void testConstructor_validPostalCode() {
        Address address = new Address(123, "Main Street", "Montreal",
                Province.QC, "h1a2b3");

        Assertions.assertEquals(123, address.getStreetNo());
        Assertions.assertEquals("Main Street", address.getStreet());
        Assertions.assertEquals("Montreal", address.getCity());
        Assertions.assertEquals(Province.QC, address.getProvince());
        Assertions.assertEquals("H1A2B3", address.getPostalCode());
    }

    @Test
    void testConstructor_invalidPostalCode() {
        Address address = new Address(123, "Main Street", "Montreal",
                Province.QC, "123ABC");

        Assertions.assertEquals(-1, address.getStreetNo());
        Assertions.assertNull(address.getStreet());
        Assertions.assertNull(address.getCity());
        Assertions.assertNull(address.getProvince());
        Assertions.assertNull(address.getPostalCode());
    }

    // Postal code setter
    @Test
    void testSetPostalCode_validPostalCode() {
        Address address = new Address(123, "Main Street", "Montreal",
                Province.QC, "H1A2B3");

        address.setPostalCode("h2b3c4");

        String expected = "H2B3C4";
        String result = address.getPostalCode();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetPostalCode_invalidPostalCode() {
        Address address = new Address(123, "Main Street", "Montreal",
                Province.QC, "H1A2B3");

        address.setPostalCode("123ABC");

        String expected = "H1A2B3";
        String result = address.getPostalCode();

        Assertions.assertEquals(expected, result);
    }
}