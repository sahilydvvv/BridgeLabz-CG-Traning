// 5. Daily Profit Best Unbroken Streak Total
// Scenario
// Shop owner Harish records daily net profit/loss across 8 bumpy days: [-2, 1, -3, 4, -1, 2, 1, -5] hundreds. He wants to know the highest combined total earned across any single unbroken run of consecutive days.
// Track current streak sum resetting to current day whenever adding yesterday makes things worse, keeping the all-time best streak seen.
// 1. Extend or Restart: Choose max(current day alone, running streak + current day).
// 2. Peak Total: Save and print the maximum unbroken streak total.
// Problem Requirement
// Find the largest sum earned across any contiguous stretch of daily profit/loss entries.
// Sample Input
// Daily Profit/Loss: [-2, 1, -3, 4, -1, 2, 1, -5]
// Sample Output
// Best Unbroken Streak Total: 6
import java.util.Scanner;
public class Daily_Profit_Best_Unbroken_Streak_Total {
    public static void main(String[] args) {
        // kadane's algorithm to find the maximum sum of a contiguous subarray
        Scanner sc = new Scanner(System.in);
        // Read the number of days
        System.out.print("Enter number of days: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number of days must be positive.");
            sc.close();
            return;
        }
        int[] profit = new int[n];
        // Read daily profit or loss
        System.out.println("enter daily profit/loss:");
        for (int i =0;i< n;i++) {
            profit[i] = sc.nextInt();
        }
        // Start both sums with the first day's value
        // int currentSum = profit[0];
        // int maxSum = profit[0];
        // for (int i= 1;i < n;i++){
        //     // Extend the current streak or restart from today
        //     currentSum = Math.max(profit[i], currentSum + profit[i]);
        //     // Save the best streak total found so far
        //     maxSum = Math.max(maxSum,currentSum);
        // }

        // this is the other way to implement kadane's algorithm
        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            currentSum += profit[i];
            maxSum = Math.max(maxSum, currentSum);

            if (currentSum < 0) {
                currentSum = 0;
            }
        }
        System.out.println("Best Unbroken Streak Total: " + maxSum);
        sc.close();
    }
}