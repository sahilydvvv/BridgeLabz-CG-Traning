// 9. Smart Thermostat Seasonal Energy Mode Selector
// Scenario
// At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and current room temperature in Celsius. In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool', <23 C triggers 'Fan Only'. In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
// Determine the active mode for Summer at 26 C and display recommended target temperature.
// Season Choice: Branch cleanly on 'S' vs 'W'.
// Temp Thresholds: Apply matching cooling/heating bands and display active mode.
// Problem Requirement
// Select the thermostat operating mode from season letter and indoor temperature.
// Sample Input
// Season: 'S' (Summer) | Room Temp: 26 C
// Sample Output
// Season: Summer | Temp: 26 C -> Mode: Eco Cool
import java.util.Scanner;

public class Smart_Thermostat_Seasonal_Energy_Mode_Selector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("press s for summer and w for winter");
        char season = sc.next().charAt(0);
        System.out.println("Enter the temperature");
        int temp = sc.nextInt();
        switch (Character.toLowerCase(season)){
            case 's':
                if(temp > 28) {
                    System.out.println("Season: Summer | Temp: " + temp + " C -> Mode: High Cool");
                }else if(temp >= 23 && temp <= 28) {
                    System.out.println("Season: Summer | Temp: " + temp + " C -> Mode: Eco Cool");
                }else{
                    System.out.println("Season: Summer | Temp: " + temp + " C -> Mode: Fan Only");
                }
                break;
            case 'w':
                if (temp < 16){
                    System.out.println("Season: Winter | Temp: " + temp + " C -> Mode: High Heat");
                }else if(temp >= 16 && temp <= 22){
                    System.out.println("Season: Winter | Temp: " + temp + " C -> Mode: Eco Heat");
                }else{
                    System.out.println("Season: Winter | Temp: " + temp + " C -> Mode: Fan Only");
                }
                break;
            default:
                System.out.println("Invalid season input");
        }
        sc.close();
    }
}
