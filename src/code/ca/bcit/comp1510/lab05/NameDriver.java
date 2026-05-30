package ca.bcit.comp1510.lab05;

/**
 * Tests the Name record by creating instances and displaying
 * results from all implemented methods.
 * 
 * @author Abdullah Munawar
 * @version 2025
 */
public class NameDriver {
    /** Constant representing the position of the character to retrieve. */
    private static final int CHAR_POS = 5;

    /**
     * The program's entry point.
     * Creates Name objects and tests their methods.
     * 
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Name n1 = new Name("Abdullah", "Hassan", "Munawar");
        Name n2 = new Name("Fatima", "Hassan", "Munawar");
        Name n3 = new Name("Yousef", "B.", "Zafar");

        System.out.println("Name 1: " + n1);
        System.out.println("Length of name: " + n1.length());
        System.out.println("Initials: " + n1.initials());
        System.out.println("5th character: " + n1.nthCharacter(CHAR_POS));
        System.out.println("Formatted name: " + n1.formattedName());
        System.out.println("Matches first"
                + "name 'Hassan': " + n1.matchesFirst("Hassan"));
        System.out.println("Same name as n2: " + n1.sameName(n2));
        System.out.println("Same name as n3: " + n1.sameName(n3));
    }
}
