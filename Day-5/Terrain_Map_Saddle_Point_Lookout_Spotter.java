// 3. Terrain Map Saddle-Point Lookout Spotter
// Scenario
// Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
// Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
// 1. Dual Condition: Cell must be minimum in its row and maximum in its column.
// 2. Output: Print the value and 1-based row/column position.
// Problem Requirement
// Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
// Sample Input
// Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
// Sample Output
// Saddle Point: 15 at (Row 3, Col 1)
import java.util.Scanner;
public class Terrain_Map_Saddle_Point_Lookout_Spotter{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows=sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols=sc.nextInt();
        int[][] grid=new int[rows][cols];
        System.out.println("Enter matrix elements row wise:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                grid[i][j]=sc.nextInt();
            }
        }
        boolean found=false;
        // Traverse each row
        for(int i=0;i<rows;i++){
            // Find minimum element in current row
            int minCol=0;
            for(int j=1;j<cols;j++){
                if(grid[i][j]<grid[i][minCol]){
                    minCol=j;
                }
            }
            // Check whether row minimum is maximum in its column
            boolean isSaddlePoint=true;
            for(int k=0;k<rows;k++){
                if(grid[k][minCol]>grid[i][minCol]){
                    isSaddlePoint=false;
                    break;
                }
            }
            // Print saddle point and its 1-based position
            if(isSaddlePoint){
                System.out.println("Saddle Point: "+grid[i][minCol]);
                System.out.println("Position: Row "+(i+1)+", Col "+(minCol+1));
                found=true;
            }
        }
        // If no saddle point exists
        if(!found){
            System.out.println("No Saddle Point Found.");
        }
        sc.close();
    }
}