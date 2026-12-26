// 6. Grid Row-Zero Cleaner (Without Chain Reaction)
// Scenario
// At GridLogic, a 3-by-3 status sheet ([[1,1,1],[1,0,1],[1,1,1]]) flags failed sectors using 0. Whenever a 0 appears, its entire row and entire column must turn to 0—careful not to turn the whole sheet into zeros accidentally while sweeping!
// First record which rows and columns hold an original 0, then apply the zeroing cleanly in a second pass.
// 1. Two-Pass Rule: Record zero rows and zero columns separately before overwriting.
// 2. Print: Display all 3 updated rows.
// Problem Requirement
// Zero out every row and column containing an original 0 inside a 3-by-3 grid without cascading.
// Sample Input

// Grid: [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
// Sample Output

// [1, 0, 1]
// [0, 0, 0]
// [1, 0, 1]
import java.util.ArrayList;
import java.util.Scanner;

public class Grid_Row_Zero_Cleaner {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();
        int[][] grid = new int[rows][cols];
        System.out.println("Enter matrix elements row wise:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        ArrayList<pair> zeroPos = new ArrayList<>();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if(grid[i][j]==0){
                    // Record the position of the zero
                    pair p=new pair(i,j);
                    zeroPos.add(p);
                }
            }
        }
        for(int i = 0;i<zeroPos.size();i++){
            int row = zeroPos.get(i).row;
            int col = zeroPos.get(i).col;
            // Zero out the entire row
            for(int j = 0;j<cols;j++){
                grid[row][j]=0;
            }
            // Zero out the entire column
            for(int j = 0;j<rows;j++){
                grid[j][col]=0;
            }

        }

        System.out.println("Updated Grid:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

}

class pair{
    int row;
    int col;
    pair(int row,int col){
        this.row=row;
        this.col=col;
    }
}
