// 7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
// Scenario
// At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, and 'U' Suite Rs 7000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.
// Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
// Base & Season: Apply 25% peak uplift directly onto the base nightly rate.
// Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.
// Problem Requirement
// Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.
// Sample Input
// Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
// Sample Output
// Nightly Rate : Rs 5850.00 3-Night Total: Rs 17550.00


import java.util.Scanner;

public class Hotel_Room_Tariff_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("room type (s/d/u):");
        char room = sc.next().toLowerCase().charAt(0);

        System.out.println("no. of nights:");
        int n = sc.nextInt();

        System.out.println("peak season");
        boolean peak = sc.nextBoolean();

        System.out.println("weekend");
        boolean wk = sc.nextBoolean();

        System.out.println("breakfast");
        boolean bf = sc.nextBoolean();

        double rate = 0;

        if(room == 's'){
            rate = 2500;
        } else if(room == 'd') {
            rate = 4000;
        } else if(room == 'u') {
            rate = 7000;
        } else {
            System.out.println("invalid room type");
            sc.close();
            return;
        }

        if(peak){
            rate += rate * 0.25;
        }

        if(wk){
            rate += 500;
        }

        if(bf){
            rate += 350;
        }
        double total = rate * n;

        System.out.printf("nightly rate : Rs %.2f%n", rate);
        System.out.printf("%d-night total: Rs %.2f", n, total);
    }
}
