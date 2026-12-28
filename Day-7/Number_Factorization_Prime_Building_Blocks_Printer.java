// 10. Number Factorization Prime Building Blocks Printer
// Scenario
// Math tutor Suresh breaks composite shipment IDs—such as 360—into their prime building blocks multiplied together (2, 2, 2, 3, 3, 5). Repeating division starting from divisor 2 cleanly strips every prime factor in ascending order.
// Print all prime factors of 360 in ascending sequence.
// 1. Divide Out Repeatedly: While divisible by d, record d and divide n by d.
// 2. Leftover Prime: If remaining n > 1 after checking up to sqrt(n), include it as the ending prime factor.
// Problem Requirement
// Break a positive whole number into its ascending prime factors with repetition.
// Sample Input

// Number: 360
// Sample Output

// Prime Factors of 360: [2, 2, 2, 3, 3, 5]

import java.util.ArrayList;
import java.util.Scanner;
public class Number_Factorization_Prime_Building_Blocks_Printer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        ArrayList<Integer> factors = new ArrayList<>();
        for (int d = 2; d <= n / d; d++) {
            while (n % d == 0) {
                factors.add(d);
                n = n / d;
            }
        }
        if (n > 1) {
            factors.add(n);
        }
        System.out.println("Prime Factors: " + factors);
        sc.close();
    }
}
