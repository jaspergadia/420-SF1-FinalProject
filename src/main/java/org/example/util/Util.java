package org.example.util;

public class Util {
    /**
     * Converts each word in a string to title case
     * @param str the input string
     * @return the string in title case, or null if the input is null
     */
    public static String toTitleCase(String str) {
        if (str == null) {
            return null;
        }

        String[] words = str.split(" ");
        String result = "";

        for (String word : words) {
            if (!word.isEmpty()) {
                if (!result.isEmpty()) {
                    result += " ";
                }

                result += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            }
        }

        return result;
    }
}