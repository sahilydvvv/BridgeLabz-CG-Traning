// 7. Stock Price Single Buy-Then-Sell Best Profit
// Scenario
// Investor Neha reviews daily share prices across 6 trading days ([70, 15, 50, 30, 65, 40]). She may buy on one day and sell strictly on a later day to earn the largest single-trade profit possible (or 0 if prices only drop).
// Track the lowest buying price seen so far as you step forward and compare today's potential sale profit against the best seen.
// 1. Buy Before Sell: Always update minimum price seen strictly up to today.
// 2. Output: Print best profit and buy/sell prices.
// Problem Requirement
// Find the maximum profit from one buy followed by one later sell across 6 daily prices.
// Sample Input


// Daily Prices (Rs): [70, 15, 50, 30, 65, 40]
// Sample Output


// Best Trade Profit: Rs 50 (Buy @ Rs 15, Sell @ Rs 65)

import java.util.Scanner;

public class Stock_Price_Single_Buy_Then_Sell_Best_Profit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of days: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number of days must be positive.");
            sc.close();
            return;
        }
        int[] prices = new int[n];
        System.out.println("Enter daily prices:");
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }
        String res="";
        int max_profit = 0;
        for(int i = 0 ;i < n;i++){
            int price = prices[i];
            for(int j = i+1;j<n;j++){
                int sellPrice = prices[j];
                int profit = sellPrice - price;
                if(profit > max_profit){
                    max_profit = profit;
                    res = "Best Trade Profit: Rs "+max_profit+" (Buy @ Rs "+price+", Sell @ Rs "+sellPrice+")";
                }

            }
        }
        System.out.println(res);
        sc.close();
    }
}
