// 6. Quadratic Equation Roots Nature and Value Finder
// Scenario
// Engineering tutor Kabir checks quick quadratic test problems of the form ax^2 + bx + c = 0 (like a=1, b=-5, c=6). Computing the discriminant (bb - 4a*c) immediately tells whether two distinct real roots exist (> 0), one repeated real root exists (== 0), or no real roots exist (< 0).
// Compute and print the discriminant, root nature, and exact real roots to two decimal places when available.
// Discriminant: D = bb - 4a*c (with a != 0).
// Cases: D > 0 prints two roots; D == 0 prints one repeated root; D < 0 prints 'Complex (No Real Roots)'.
// Problem Requirement
// Classify the roots of a quadratic equation using its discriminant and display real root values when they exist.
// Sample Input
// Coefficients: a = 1, b = -5, c = 6
// Sample Output
// Discriminant: 1.00 | Nature: Two Real Roots Root 1: 3.00 | Root 2: 2.00
import java.util.Scanner;
public class Quadratic_EquationRoots_Nature_And_ValueFinder{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        if (a == 0){
            System.out.println("a cannot be 0");
        } else{
            double d = (b*b) -(4 *a* c);

            if(d > 0){
                double root1 = (-b + Math.sqrt(d))/(2 * a);
                double root2 = (-b - Math.sqrt(d))/(2 * a);

                System.out.printf("discriminant: %.2f | nature: two real roots Root 1: %.2f | Root 2: %.2f", d, root1, root2);
            } else if (d == 0) {
                double root = -b / (2 * a);
                System.out.printf("discriminant: %.2f | nature: one repeated root Root: %.2f", d, root);
            } else{
                System.out.printf("discriminant: %.2f | nature: Complex (no real roots)", d);
            }
        }
    }
}