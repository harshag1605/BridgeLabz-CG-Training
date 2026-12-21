// 7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
// Scenario
// At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, 
// and 'U' Suite Rs 7000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, 
// and optional breakfast adds Rs 350 per night.
// Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
// 1. Base & Season: Apply 25% peak uplift directly onto the base nightly rate.
// 2. Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.
// Problem Requirement
// Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.
// Sample Input
// Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
// Sample Output
// Nightly Rate : Rs 5850.003-Night Total: Rs 17550.00

package Day_2;
import java.util.*;

public class Hotel_tarrif{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Room(S,D,U): ");
        char room = sc.next().toUpperCase().charAt(0);

        System.out.println("Enter Nights: ");
        int night = sc.nextInt();

        System.out.println("Is Peak Season: ");
        boolean peak_season = sc.nextBoolean();

        System.out.println("Is Weekend: ");
        boolean weekend = sc.nextBoolean();

        System.out.println("Is Breakfast: ");
        boolean breakfast = sc.nextBoolean();

        double nightly_rate = 0;
        if(room == 'S'){
            nightly_rate = 2500;
            if(peak_season) nightly_rate += nightly_rate*0.25;
            if(weekend) nightly_rate += 500;
            if(breakfast) nightly_rate += 350;
        }
        else if(room == 'D'){
            nightly_rate = 4000;
            if(peak_season) nightly_rate += nightly_rate*0.25;
            if(weekend) nightly_rate += 500;
            if(breakfast) nightly_rate += 350;
        }
        else{
            nightly_rate = 7000;
            if(peak_season) nightly_rate += nightly_rate*0.25;
            if(weekend) nightly_rate += 500;
            if(breakfast) nightly_rate += 350;
        }
        double total = nightly_rate * night;
        System.out.println("Nightly Rate : Rs"+nightly_rate+" . " + night+"-Night total: Rs"+total);
        sc.close();
    }
}