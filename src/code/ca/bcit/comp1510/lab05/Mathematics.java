package ca.bcit.comp1510.lab05;

/**
 * Provides simple mathematical operations for testing.
 * Includes constants and methods for circle area, integer sums,
 * and number checks.
 * 
 * @author Abdullah Munawar
 * @version 2025
 */
public class Mathematics {
    /**
     * The approximate value of PI.
     */
    public static final double PI = 3.14159;

    /**
     * Calculates the area of a circle using the formula A = (pi)r^2.
     * 
     * @param radius the radius of the circle
     * @return the area of the circle
     */
    public double getCircleArea(double radius) {
        return PI * Math.pow(radius, 2);
    }

    /**
     * Returns the sum of all positive integers between
     * 0 and the specified value inclusive.
     * Returns 0 if the value is 0 or negative.
     * 
     * @param n the upper bound of the range
     * @return the sum of integers from 1 to n (or 0 if n <= 0)
     */
    public int sumOfInts(int n) {
        if (n <= 0) {
            return 0;
        }

        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    /**
     * Determines whether the given integer is positive.
     * 
     * @param n the number to test
     * @return true if n is greater than 0, otherwise false
     */
    public boolean isPositive(int n) {
        return n > 0;
    }

    /**
     * Determines whether the given integer is even.
     * 
     * @param n the number to test
     * @return true if n is divisible by 2, otherwise false
     */
    public boolean isEven(int n) {
        return n % 2 == 0;
    }

    /**
     * Returns the sum of all even numbers between 0 and
     * the specified value inclusive.
     * Works correctly for both positive and negative inputs.
     * 
     * Examples:
     * - sumOfEvens(10) = 0 + 2 + 4 + 6 + 8 + 10 = 30
     * - sumOfEvens(-10) = 0 + (-2) + (-4) + (-6) + (-8) + (-10) = -30
     * 
     * @param n the upper (or lower) bound
     * @return the sum of even integers from 0 to n inclusive
     */
    public int sumOfEvens(int n) {
        int sum = 0;

        if (n >= 0) {
            for (int i = 0; i <= n; i++) {
                if (isEven(i)) {
                    sum += i;
                }
            }
        } else {
            for (int i = 0; i >= n; i--) {
                if (isEven(i)) {
                    sum += i;
                }
            }
        }
        return sum;
    }
}
