// 4. Clock Angle Between Hour and Minute Hands
// Scenario
// At Heritage Clockmakers, apprentice Karan checks the accuracy of large lobby analog clocks by calculating the smaller angle in degrees between the hour hand and the minute hand at any given time (such as 3:30).
// Remember the minute hand moves 6 degrees per minute, while the hour hand moves 30 degrees per hour plus 0.5 degrees per minute. Report the smaller angle (0 to 180 degrees).
// Hand Positions: Hour angle = (hour % 12) * 30 + minute * 0.5; minute angle = minute * 6.
// Smaller Angle: Absolute difference between hands, subtracting from 360 if above 180.
// Problem Requirement
// Compute the smaller angle in degrees between the hour and minute hands for a given hour and minute.
// Sample Input
// Time: 3:30
// Sample Output
// Smaller Hand Angle at 3:30 -> 75.0 degrees

import java.util.Scanner;
public class Clock_Angle_Between_Hour_and_Minute_Hands {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter hour: ");
        int hour = sc.nextInt();

        System.out.print("enter minute: ");
        int minute = sc.nextInt();

        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
            System.out.println("Invalid time!");
            sc.close();
            return;
        }

        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;

        double angle = Math.abs(hourAngle - minuteAngle);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.printf("Smaller Hand Angle -> %.1f degrees%n", angle);

        sc.close();
    }
}
