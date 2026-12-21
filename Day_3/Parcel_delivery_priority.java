package Day_3;

// 15. Parcel Delivery Priority Lane Score Assigner
// Scenario
// Before morning dispatch, supervisor Rakesh computes a simple numeric priority rating: fragile adds +40 points, 
// perishable adds +50 points, express adds +30 points, and distance over 200 km adds +20 points. 
// Ratings >= 80 label 'Tier-1 Urgent', 40-79 label 'Tier-2 Fast', and <40 label 'Tier-3 Standard'.
// Evaluate a fragile, express, 250 km parcel (non-perishable) and print its score and label.
// 1. Additive Points: Fragile (+40), Perishable (+50), Express (+30), Distance > 200 km (+20).
// 2. Tiers: >=80 Urgent, >=40 Fast, <40 Standard.
// Problem Requirement
// Sum conditional priority points for a shipment and assign its urgency tier.
// Sample Input
// Fragile: Yes | Perishable: No | Express: Yes | Distance: 250 km
// Sample Output
// Priority Score: 90 | Tier: Tier-1 Urgent

import java.util.*;

public class Parcel_delivery_priority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Is Fragile: ");
        boolean fragile = sc.nextBoolean();

        System.out.println("Is Perishable: ");
        boolean perishable = sc.nextBoolean();

        System.out.println("Is Express: ");
        boolean express = sc.nextBoolean();

        System.out.println("Enter Distance: ");
        int distance = sc.nextInt();

        int priority_score = 0;
        if(fragile) priority_score += 40;
        if(perishable) priority_score += 50;
        if(express) priority_score += 30;
        if(distance > 200) priority_score += 20;

        String tier = "";

        if(priority_score >= 80) tier = "Tier-1 Urgent";
        else if(priority_score >= 40) tier = "Tier-2 Fast";
        else if(priority_score < 40) tier = " Tier-3 Standard";

        System.out.printf("Priority Score: %d | Tier: %s\n",priority_score,tier);
        sc.close();
    }
}
