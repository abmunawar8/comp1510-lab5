package ca.bcit.comp1510.lab05;

/**
 * Represents a cube in 3D space defined by its coordinates and edge length.
 * Provides methods to calculate its surface area, volume, and diagonals.
 * 
 * @author Abdullah Munawar
 * @version 1.0
 * @param x the x-coordinate of the cube's center
 * @param y the y-coordinate of the cube's center
 * @param z the z-coordinate of the cube's center
 * @param edgeLength the length of one edge of the cube
 */
public record Cube(double x, double y, double z, double edgeLength) {
    /** Constant for the number of faces used in surface area (6 * a^2). */
    private static final int NUMBER_OF_FACES = 6;

    /** Constant for the square exponent (a^2). */
    private static final int SQUARE = 2;

    /** Constant for the cube exponent (a^3). */
    private static final int CUBE = 3;

    /** Constant for the square root of 2 (face diagonal). */
    private static final double ROOT_TWO = Math.sqrt(2.0);

    /** Constant for the square root of 3 (space diagonal). */
    private static final double ROOT_THREE = Math.sqrt(3.0);

    /**
     * Returns the surface area of the cube.
     * Formula: A = 6a^2
     * 
     * @return surface area as a double
     */
    public double surfaceArea() {
        return NUMBER_OF_FACES * Math.pow(edgeLength, SQUARE);
    }

    /**
     * Returns the volume of the cube.
     * Formula: V = a^3
     * 
     * @return volume as a double
     */
    public double volume() {
        return Math.pow(edgeLength, CUBE);
    }

    /**
     * Returns the face diagonal of the cube.
     * Formula: F = sqrt(2) * a
     * 
     * @return face diagonal as a double
     */
    public double faceDiagonal() {
        return ROOT_TWO * edgeLength;
    }

    /**
     * Returns the space diagonal of the cube.
     * Formula: S = sqrt(3) * a
     * 
     * @return space diagonal as a double
     */
    public double spaceDiagonal() {
        return ROOT_THREE * edgeLength;
    }

    /**
     * Returns a string representation of the cube including
     * its coordinates, edge length, and calculated properties.
     * 
     * @return a formatted string describing the cube
     */
    @Override
    public String toString() {
        return String.format(
            "Cube centered at (%.2f, %.2f, %.2f) with edge length %.2f%n"
            + "Surface Area: %.3f%nVolume: %.3f%nFace Diagonal: %.3f%nSpace "
            + "Diagonal: %.3f", x, y, z, edgeLength, surfaceArea(), volume(),
            faceDiagonal(), spaceDiagonal());
    }
}
