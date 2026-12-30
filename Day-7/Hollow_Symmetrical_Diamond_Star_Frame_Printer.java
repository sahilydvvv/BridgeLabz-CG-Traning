// 9. Hollow Symmetrical Diamond Star Frame Printer
// Scenario
// Craft fair designer Maya stencils a neat 7-row symmetrical hollow diamond using '*' edges and blank inner spaces—widening from Row 1 to Row 4, then mirroring cleanly back down to Row 7.
// Print the full upper and lower halves using nested spacing and border rules.
// 1. Symmetry: Half-height 4 builds 7 rows total (rows 1..4 up, 3..1 down).
// 2. Hollow Edges: Only outer star borders print '*' while inner cells stay spaces.
// Problem Requirement
// Print a 7-row hollow symmetrical star diamond using nested repetitions.
// Sample Input


// Half Height: 4 (Total 7 rows)
// Sample Output


//     *
//   * *
// *     *
// *     *
// *     *
//   * *
//    *


public class Hollow_Symmetrical_Diamond_Star_Frame_Printer {
    public static void main(String[] args) {
        int n = 4;
        // Upper half
        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            // Print stars and inner spaces
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j == 1 || j == 2 * i - 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        // Lower half
        for (int i = n - 1; i >= 1; i--) {
            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            // Print stars and inner spaces
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j == 1 || j == 2 * i - 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
