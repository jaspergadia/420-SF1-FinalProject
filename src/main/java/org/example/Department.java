package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.example.util.Util;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private String departmentId;
    private String departmentName;

    @Getter
    private static int nextId = 1;

    // Constructor
    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId++);
            this.departmentName = Util.toTitleCase(departmentName);
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    // Department name validation
    /**
     * Checks if a department name contains only letters and spaces.
     * @param departmentName the input department name
     * @return true if the department name is valid, otherwise false
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.trim().isEmpty()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {
            char character = departmentName.charAt(i);

            if (!Character.isLetter(character) && character != ' ') {
                return false;
            }
        }

        return true;
    }

    /**
     * Sets the department name if it is valid.
     * @param departmentName the input department name
     */
    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }
}