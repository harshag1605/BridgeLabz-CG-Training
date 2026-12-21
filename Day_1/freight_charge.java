package Day_1;
// 2. Freight Cargo Multi-Zone Distance and Hazard Tariff
// Scenario
// At Continental Haulage, dispatchers price shipments using destination zone ('N' = North Rs 12/kg, 
// 'S' = South Rs 15/kg, 'E' = East Rs 18/kg, 'W' = West Rs 14/kg). 
// Shipments weighing over 50 kg carry a 10% heavy-load handling fee, 
// and hazardous cargo adds a flat Rs 500.00 safety escort surcharge. Finally, 
// priority overnight service multiplies the combined charge by 1.25.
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

import java.util.*;

public class freight_charge{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Zone: ");
        char zone = sc.next().toUpperCase().charAt(0);

        System.out.println("Enter Weight: ");
        double weight = sc.nextDouble();

        System.out.println("Is Hazardous: ");
        boolean hazardous = sc.nextBoolean();

        System.out.println("Is Priority: ");
        boolean priority = sc.nextBoolean();

        double price = 0;
        if(zone == 'E') price = 18;
        else if(zone == 'W') price = 14;
        else if(zone == 'N') price = 12;
        else price = 15;

        double zone_charge = weight*price;
        double heavy_fee = zone_charge;
        if(weight > 50) heavy_fee *= 0.1;
        double hazard_fee = 0;
        if(hazardous) hazard_fee = 500;

        double priority_total = (zone_charge + heavy_fee + hazard_fee);
        if(priority) priority_total *= 1.25;
        System.out.println("Zone Base Charge: "+ zone_charge);
        System.out.println("Heavy Fee(10%): "+heavy_fee);
        System.out.println("Hazard Escort Fee: "+ hazard_fee);
        System.out.println("Priority Total: "+ priority_total);

        sc.close();
    }
}