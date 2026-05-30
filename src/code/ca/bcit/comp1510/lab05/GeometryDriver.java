package ca.bcit.comp1510.lab05;

import java.util.Scanner;

/**
 * GeometryDriver class tests the Sphere, Cube, and Cone records
 * by prompting the user for input and displaying their calculated properties.
 * 
 * Demonstrates method calls, record usage, and formatted output.
 * 
 * @author Abdullah Munawar
 * @version 1.0
 */
public class GeometryDriver {
    /**
     * The entry point of the program.
     * Prompts the user for shape dimensions, creates corresponding records,
     * and displays their calculated surface areas, volumes, and other details.
     * 
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // --- Sphere ---
        System.out.print("Enter the x, y, and z coordinates"
                + " of the sphere's center: ");
        double sx = scan.nextDouble();
        double sy = scan.nextDouble();
        double sz = scan.nextDouble();

        System.out.print("Enter the radius of the sphere: ");
        double sRadius = scan.nextDouble();

        Sphere sphere = new Sphere(sx, sy, sz, sRadius);
        System.out.println("\n" + sphere);

        // --- Cube ---
        System.out.print("\nEnter the x, y, and z coordinates"
                + " of the cube's center: ");
        double cx = scan.nextDouble();
        double cy = scan.nextDouble();
        double cz = scan.nextDouble();

        System.out.print("Enter the edge length of the cube: ");
        double cEdge = scan.nextDouble();

        Cube cube = new Cube(cx, cy, cz, cEdge);
        System.out.println("\n" + cube);

        // --- Cone ---
        System.out.print("\nEnter the radius and height of the cone: ");
        double coneRadius = scan.nextDouble();
        double coneHeight = scan.nextDouble();

        Cone cone = new Cone(coneRadius, coneHeight);
        System.out.println("\n" + cone);

        scan.close();
    }
}
