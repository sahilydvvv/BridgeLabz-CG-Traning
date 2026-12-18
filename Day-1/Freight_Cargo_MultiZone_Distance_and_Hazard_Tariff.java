// 2. Freight Cargo Multi-Zone Distance and Hazard Tariff
// Scenario
// At Continental Haulage, dispatchers price shipments using destination zone ('N' = North Rs 12/kg, 'S' = South Rs 15/kg, 'E' = East Rs 18/kg, 'W' = West Rs 14/kg). Shipments weighing over 50 kg carry a 10% heavy-load handling fee, and hazardous cargo adds a flat Rs 500.00 safety escort surcharge. Finally, priority overnight service multiplies the combined charge by 1.25.
// Calculate the full tariff for a 60 kg hazardous priority shipment heading to Zone 'E'.
// Zone Base: Multiply weight by zone rate (N:12, S:15, E:18, W:14).
// Surcharges: Add 10% of base if weight > 50 kg, then add Rs 500.00 if hazardous.
// Priority Multiplier: Multiply combined total by 1.25 when overnight priority is selected.
// Problem Requirement
// Compute total freight charge combining zone rate, heavy-load fee, hazard escort fee, and priority multiplier.
// Sample Input
// Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes
// Sample Output
// Zone Base Charge  : Rs 1080.00 Heavy Fee (10%)   : Rs 108.00 Hazard Escort Fee : Rs 500.00 Priority Total    : Rs 2110.00

import java.util.Scanner;
public class Freight_Cargo_MultiZone_Distance_and_Hazard_Tariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter destination zone (N/S/E/W): ");
        char zone = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter cargo weight: ");
        double weight = sc.nextDouble();

        System.out.print("Is cargo hazardous? (true/false): ");
        boolean hazardous = sc.nextBoolean();

        System.out.print("Is priority service selected? (true/false): ");
        boolean priority = sc.nextBoolean();

        double rate = 0;

        switch (zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
                System.out.println("Invalid Zone!");
                sc.close();
                return;
        }

        double baseCharge = weight * rate;
        double heavyFee = 0;

        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        double hazardFee = 0;

        if (hazardous) {
            hazardFee = 500;
        }

        double total = baseCharge + heavyFee + hazardFee;

        if (priority) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);

        sc.close();
    }
}
