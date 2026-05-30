package ca.bcit.comp1510.lab05;

/**
 * Represents a right circular cone defined by its radius and height.
 * Provides methods to calculate its volume, slant height, and surface area.
 * 
 * @author Abdullah Munawar
 * @version 1.0
 * @param radius the radius of the cone's base
 * @param height the height of the cone
 */
public record Cone(double radius, double height) {
    /** Constant for the volume denominator (1 / 3). */
    private static final double ONE_THIRD = 1.0 / 3.0;

    /** Constant for the square exponent. */
    private static final int SQUARE = 2;

    /**
     * Returns the volume of the cone.
     * Formula: V = (1/3) * pi * r^2 * h
     * 
     * @return volume as a double
     */
    public double volume() {
        return ONE_THIRD * Math.PI * Math.pow(radius, SQUARE) * height;
    }

    /**
     * Returns the slant height of the cone.
     * Formula: SH = sqrt(r^2 + h^2)
     * 
     * @return slant height as a double
     */
    public double slantHeight() {
        return Math.sqrt(Math.pow(radius, SQUARE) + Math.pow(height, SQUARE));
    }

    /**
     * Returns the surface area of the cone.
     * Formula: A = (pi)r^2 + (pi)r * slantHeight
     * 
     * @return surface area as a double
     */
    public double surfaceArea() {
        return Math.PI * Math.pow(radius, SQUARE) + Math.PI
                * radius * slantHeight();
    }

    /**
     * Returns a string representation of the cone including
     * its dimensions and calculated properties.
     * 
     * @return a formatted string describing the cone
     */
    @Override
    public String toString() {
        return String.format(
            "Cone with radius %.2f and height %.2f%n"
            + "Volume: %.3f%nSlant Height: %.3f%nSurface Area: %.3f",
            radius, height, volume(), slantHeight(), surfaceArea());
    }
}
