// 8. Warehouse Four-Corner Overlap Rectangle Checker
// Scenario
// At MegaBay Storage, floor planner Sanjay verifies whether two reserved rectangular floor zones overlap on the ground map. Zone 1 spans bottom-left (0,0) to top-right (5,5), while Zone 2 spans (3,3) to (8,8). Two rectangles fail to overlap only when one sits completely left, right, above, or below the other.
// Check both zones and also report the overlapping area in square meters if they collide.
// Overlap Area: Compute overlap width = min(x2, x4) - max(x1, x3) and height = min(y2, y4) - max(y1, y3).
// Verdict: Overlap exists when width > 0 AND height > 0.
// Problem Requirement
// Detect whether two axis-aligned rectangles overlap and compute the overlap area.
// Sample Input
// Zone 1: (0,0) to (5,5) | Zone 2: (3,3) to (8,8)
// Sample Output
// Zones Overlap: Yes | Overlap Area: 4 sq.m


import java.util.Scanner;
public class Warehouse_Four_Corner_Overlap_Rectangle_Checker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Zone 1 coordinates
        System.out.println("Enter Zone 1 coordinates:");

        System.out.print("Enter x1 (left): ");
        int x1 = sc.nextInt();

        System.out.print("Enter y1 (bottom): ");
        int y1 = sc.nextInt();

        System.out.print("Enter x2 (right): ");
        int x2 = sc.nextInt();

        System.out.print("Enter y2 (top): ");
        int y2 = sc.nextInt();

        // Zone 2 coordinates
        System.out.println("Enter Zone 2 coordinates:");

        System.out.print("Enter x3 (left): ");
        int x3 = sc.nextInt();

        System.out.print("Enter y3 (bottom): ");
        int y3 = sc.nextInt();

        System.out.print("Enter x4 (right): ");
        int x4 = sc.nextInt();

        System.out.print("Enter y4 (top): ");
        int y4 = sc.nextInt();

        // Check overlap
        boolean overlap = !(x2 <= x3 || x4 <= x1 || y2 <= y3 || y4 <= y1);

        if (overlap) {
            int width = Math.min(x2, x4) - Math.max(x1, x3);
            int height = Math.min(y2, y4) - Math.max(y1, y3);
            int area = width * height;
            System.out.println("Zones Overlap: Yes");
            System.out.println("Overlap Area: " + area + " sq.m.");
        } else {
            System.out.println("Zones Overlap: No");
            System.out.println("Overlap Area: 0 sq.m.");
        }

        sc.close();
    }
}

