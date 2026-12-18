// 3. Calendar Next-Day Date Rollover Calculator
// Scenario
// Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, month, and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.
// Compute tomorrow's exact date starting from 28-02-2024 and verify it rolls smoothly to 29-02-2024.
// Month Length Rule: Handle 31-day months, 30-day months, and leap-aware February.
// Year Rollover: December 31 moves to 01-01 of (year + 1).
// Problem Requirement
// Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover.
// Sample Input
// Current Date: 28-02-2024
// Sample Output
// Next Date: 29-02-2024

import java.util.Scanner;
public class Calendar_Next_Day_Date_Rollover_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter day: ");
        int day = sc.nextInt();

        System.out.print("enter month: ");
        int month = sc.nextInt();

        System.out.print("enter year: ");
        int year = sc.nextInt();

        int daysInMonth;

        switch (month) {
            case 1: case 3: case 5: case 7:
            case 8: case 10: case 12:
                daysInMonth = 31;
                break;

            case 4: case 6: case 9: case 11:
                daysInMonth = 30;
                break;

            case 2:
                if (year % 400 == 0 ||
                    (year % 4 == 0 && year % 100 != 0)) {
                    daysInMonth = 29;
                } else {
                    daysInMonth = 28;
                }
                break;

            default:
                System.out.println("Invalid month!");
                sc.close();
                return;
        }

        if (day < 1 || day > daysInMonth) {
            System.out.println("Invalid date!");
            sc.close();
            return;
        }

        if (day < daysInMonth) {
            day++;
        } else {
            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            } else {
                month++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n",day, month, year);

        sc.close();
    }
}
