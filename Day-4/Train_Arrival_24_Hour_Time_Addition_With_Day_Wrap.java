// 14. Train Arrival 24-Hour Time Addition With Day Wrap
// Scenario
// Station announcer Meera adds a train's travel duration (in minutes) onto its departure time (24-hour HH and MM) to announce the exact arrival clock time and note how many days later it arrives.
// Starting at 22:45 with a 195-minute journey, compute exact arrival day offset and HH:MM.
// 1. Convert to Total Minutes: (hour * 60 + minute) + duration.
// 2. Wrap Days: Days ahead = total / 1440; remaining minutes split back into HH and MM.
// Problem Requirement
// Add travel minutes onto a 24-hour departure time and compute arrival time and day rollover.
// Sample Input
// Departure: 22:45 | Travel Duration: 195 minutes
// Sample Output
// Arrival Time: 02:00 (+1 day)

import java.util.Scanner;

public class Train_Arrival_24_Hour_Time_Addition_With_Day_Wrap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Departure Time (HH MM): ");
        int departureHour = sc.nextInt();
        int departureMinute = sc.nextInt();

        System.out.print("Enter Travel Duration (minutes): ");
        int travelDuration = sc.nextInt();

        // Step 1: Convert departure time into total minutes
        int totalMinutes = (departureHour * 60) + departureMinute;

        // Step 2: Add travel duration
        totalMinutes += travelDuration;

        // Step 3: Calculate days ahead
        int daysAhead = totalMinutes / 1440;

        // Step 4: Calculate remaining minutes
        int remainingMinutes = totalMinutes % 1440;

        // Step 5: Convert remaining minutes into HH:MM
        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        // Display result
        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",arrivalHour, arrivalMinute, daysAhead);
        sc.close();
    }
}
