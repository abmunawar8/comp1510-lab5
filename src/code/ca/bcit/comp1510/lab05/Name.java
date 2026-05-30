package ca.bcit.comp1510.lab05;

/**
 * Represents a person's full name (first, middle, last) using a record.
 * Demonstrates record parameters, implicit constructor/accessors, and
 * additional helper methods for working with names.
 * 
 * @author Abdullah Munawar
 * @version 2025
 * 
 * @param first  the first name
 * @param middle the middle name
 * @param last   the last name
 */
public record Name(String first, String middle, String last) {
    /**
     * Returns the total length of the full name (sum of first, middle,
     * and last lengths).
     * 
     * @return total number of characters in the full name
     */
    public int length() {
        return first.length() + middle.length() + last.length();
    }

    /**
     * Returns the initials of the name in uppercase.
     * 
     * @return a String of three uppercase initials
     */
    public String initials() {
        return ("" + first.charAt(0) + middle.charAt(0)
        + last.charAt(0)).toUpperCase();
    }

    /**
     * Returns the nth character (1-based index) from the full concatenated name
     * (first + middle + last).
     * 
     * @param n index of the character to return (1 = first character)
     * @return the nth character in the full name
     * @throws IndexOutOfBoundsException if n is out of range
     */
    public char nthCharacter(int n) {
        String fullName = first + middle + last;
        if (n < 1 || n > fullName.length()) {
            System.out.println("Index " + n + " is out of range.");
        }
        return fullName.charAt(n - 1);
    }

    /**
     * Returns a formatted string: "Last, First Middle".
     * 
     * @return the name in "Last, First Middle" format
     */
    public String formattedName() {
        return last + ", " + first + " " + middle;
    }

    /**
     * Returns true if the given String equals the first name.
     * 
     * @param possibleFirst a String to compare with the first name
     * @return true if the parameter matches the first name
     */
    public boolean matchesFirst(String possibleFirst) {
        return first.equals(possibleFirst);
    }

    /**
     * Returns true if another Name object has the same first,
     * middle, and last names.
     * 
     * @param other another Name object
     * @return true if all three parts match this Name
     */
    public boolean sameName(Name other) {
        if (other == null) {
            return false;
        }
        return first.equals(other.first)
                && middle.equals(other.middle)
                && last.equals(other.last);
    }

    /**
     * Returns the full name as a single String with spaces.
     * 
     * @return full name (first middle last)
     */
    @Override
    public String toString() {
        return first + " " + middle + " " + last;
    }
}
