package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
@Setter
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    // Constructor
    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.streetNo = -1;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }

    // Postal code validation
    /**
     * Checks if a postal code follows the correct format.
     * @param postalCode the input postal code
     * @return true if the postal code is valid, otherwise false
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }

        for (int i = 0; i < postalCode.length(); i++) {
            char character = postalCode.charAt(i);

            if (i % 2 == 0) {
                if ((character < 'A' || character > 'Z') && (character < 'a' || character > 'z')) {
                    return false;
                }
            } else {
                if (character < '0' || character > '9') {
                    return false;
                }
            }
        }

        return true;
    }

    /**
     * Sets the postal code if it is valid.
     * @param postalCode the input postal code
     */
    public void setPostalCode(String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        }
    }
}