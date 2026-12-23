// 2. Grid 90-Degree Clockwise Floor Plan Rotator
// Scenario
// Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise so the top entrance faces right instead.
// Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.
// 1. Two-Step Rotation: First flip across main diagonal, then reverse each row left to right.
// 2. Print: Display all 3 rotated rows.
// Problem Requirement
// Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.
// Sample Input
// Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Sample Output
// Rotated 90 Clockwise:
// [7, 4, 1]
// [8, 5, 2]
// [9, 6, 3]

import java.util.Scanner;

public class Grid_90_Degree_Clockwise_Floor_Plan_Rotator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows and columns:");
        int n = sc.nextInt();
        int m = sc.nextInt();
        int [][] grid = new int[n][m];
        System.out.println("enter matrix elements row wise:");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                grid[i][j]=sc.nextInt();
            }
        }
        // transpose the matrix
        transpose(grid);
        // swapping left and right columns
        int left = 0;
        int right = grid[0].length-1;
        while(left<right){
            for(int i=0;i<grid.length;i++){
                int temp = grid[i][left];
                grid[i][left] = grid[i][right];
                grid[i][right] = temp;
            }
            left++;
            right--;
        }
        System.out.println("Rotated 90 Clockwise:");
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                System.out.print(grid[i][j]+" ");
            }
            System.out.println();
        }


    }
    public static void transpose(int[][] grid){
        for(int i =0;i<grid.length;i++){
            for(int j=i;j<grid[0].length;j++){
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }
    }
}
