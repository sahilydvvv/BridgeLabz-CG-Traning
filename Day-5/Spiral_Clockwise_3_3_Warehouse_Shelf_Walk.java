// 1. Spiral Clockwise 3x3 Warehouse Shelf Walk
// Scenario
// Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell.
// Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
// 1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
// 2. Output: Print all 9 visited bin numbers in spiral order.
// Problem Requirement
// Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
// Sample Input
// 3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Sample Output
// Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]
import java.util.ArrayList;
import java.util.Scanner;
public class Spiral_Clockwise_3_3_Warehouse_Shelf_Walk {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Taking matrix dimensions from user
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();
        int[][] grid = new int[rows][cols];
        // Taking matrix elements from user
        System.out.println("Enter matrix elements row wise:");

        for (int i =0;i<rows;i++){
            for (int j = 0;j< cols; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        ArrayList<Integer> spiralOrder = new ArrayList<>();

        int top = 0, bottom = rows -1;
        int left = 0, right = cols- 1;

        while (top <= bottom && left <= right) {
            // 1. Traverse top row: Left to Right
            for (int i =left; i <= right; i++) {
                spiralOrder.add(grid[top][i]);
            }
            top++;

            // 2. Traverse right column: Top to Bottom
            for(int i=top;i<= bottom;i++){
                spiralOrder.add(grid[i][right]);
            }
            right--;

            // 3. Traverse bottom row: Right to Left
            if(top <= bottom){
                for(int i =right;i>=left;i--){
                    spiralOrder.add(grid[bottom][i]);
                }
                bottom--;
            }

            // 4. Traverse left column: Bottom to Top
            if (left<=right){
                for(int i =bottom;i>=top;i--){
                    spiralOrder.add(grid[i][left]);
                }
                left++;
            }
        }
        System.out.println("Spiral Order: " + spiralOrder);
        sc.close();
    }
}

