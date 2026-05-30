package ca.bcit.comp1510.lab05;

/**
 * Represents a sphere in 3D space defined by its coordinates and radius.
 * Provides methods to calculate its surface area and volume.
 * 
 * @author Abdullah Munawar
 * @version 1.0
 * @param x the x-coordinate of the sphere's center
 * @param y the y-coordinate of the sphere's center
 * @param z the z-coordinate of the sphere's center
 * @param radius the radius of the sphere
 */
public record Sphere(double x, double y, double z, double radius) {
    /** Constant for surface area multiplier. */
    private static final double SURFACE_AREA_MULTIPLIER = 4.0;

    /** Constant for volume numerator. */
    private static final double VOLUME_NUMERATOR = 4.0;

    /** Constant for volume denominator. */
    private static final double VOLUME_DENOMINATOR = 3.0;

    /** Constant for square exponent. */
    private static final int SQUARE = 2;

    /** Constant for cube exponent. */
    private static final int CUBE = 3;

    /**
     * Returns the surface area of the sphere.
     * Formula: A = 4 * pi * r^2
     * 
     * @return surface area as a double
     */
    public double surfaceArea() {
        return SURFACE_AREA_MULTIPLIER * Math.PI * Math.pow(radius, SQUARE);
    }

    /**
     * Returns the volume of the sphere.
     * Formula: V = (4/3) * pi * r^3
     * 
     * @return volume as a double
     */
    public double volume() {
        return (VOLUME_NUMERATOR / VOLUME_DENOMINATOR)
                * Math.PI * Math.pow(radius, CUBE);
    }

    /**
     * Returns a string representation of the sphere including
     * its coordinates, radius, surface area, and volume.
     * 
     * @return a formatted string describing the sphere
     */
    @Override
    public String toString() {
        return String.format(
            "Sphere centered at (%.2f, %.2f, %.2f) with radius %.2f%n"
            + "Surface Area: %.3f%nVolume: %.3f",
            x, y, z, radius, surfaceArea(), volume());
    }
}
