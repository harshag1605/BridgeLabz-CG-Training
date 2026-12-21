package Day_3;

// 12. Water Supply Meter Tiered Commercial Bill
// Scenario
// CityWater bills shops in kiloliters: 0-20 kL @ Rs 15, 21-50 kL @ Rs 28, above 50 kL @ Rs 42. 
// Shops using under 15 kL earn a Rs 100 conservation rebate; shops exceeding 60 kL pay a 12% water-stress 
// levy on the usage charge.
// Calculate the bill for a restaurant consuming 65 kL for the current month.
// 1. Progressive Slabs: First 20 @ Rs 15, next 30 @ Rs 28, remainder @ Rs 42.
// 2. Rebate / Levy: Under 15 kL deducts Rs 100; above 60 kL adds 12% levy on usage charge.
// Problem Requirement
// Compute a commercial water bill across three progressive slabs plus rebate or high-usage levy.
// Sample Input
// Usage: 65 kL
// Sample Output
// Usage Charge: Rs 1770.00 | Levy (12%): Rs 212.40 | Total: Rs 1982.40

import java.util.*;

public class Water_supply_meter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Usage: ");
        int usage = sc.nextInt();

        double charge = 0.0;
        if(usage > 0){
            charge += (Math.min(20,usage))*15;
        }
        if(usage > 20){
            charge += (Math.min(usage,50)-20)*28;
        }
        if(usage > 50){
            charge += (usage-50)*42;
        }

        double levy = charge * 0.12;
        double total = charge+levy;

        System.out.printf("Usage Charge: Rs %.2f | Levy (12%%): Rs %.2f | Total: Rs %.2f\n",charge,levy,total);
        sc.close();
    }
}
