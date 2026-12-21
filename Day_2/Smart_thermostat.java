package Day_2;
// 9. Smart Thermostat Seasonal Energy Mode Selector
// Scenario
// At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and 
// current room temperature in Celsius. In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool', 
// <23 C triggers 'Fan Only'. In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
// Determine the active mode for Summer at 26 C and display recommended target temperature.
// 1. Season Choice: Branch cleanly on 'S' vs 'W'.
// 2. Temp Thresholds: Apply matching cooling/heating bands and display active mode.
// Problem Requirement
// Select the thermostat operating mode from season letter and indoor temperature.
// Sample Input
// Season: 'S' (Summer) | Room Temp: 26 C
// Sample Output
// Season: Summer | Temp: 26 C -> Mode: Eco Cool

import java.util.*;

public class Smart_thermostat{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Season (S,W): ");
        char season = sc.next().toUpperCase().charAt(0);

        System.out.println("Enter Room temp: ");
        int temp = sc.nextInt();

        if(season == 'S'){
            if(temp > 28){
                System.out.println("Season: Summer  |  Temp: "+temp+" C  -> Mode: High Cool");
            }
            else if( temp>=23 && temp <= 28){
                System.out.println("Season: Summer  |  Temp: "+temp+" C  -> Mode: Eco Cool");
            }
            else if(temp < 23){
                System.out.println("Season: Summer  |  Temp: "+temp+" C  -> Mode: Fan Only");
            }
        }
        else{
            if(temp < 16){
                System.out.println("Season: Winter  |  Temp: "+temp+" C  -> Mode: High heat");
            }
            if(temp >= 16 && temp <= 22){
                System.out.println("Season: Winter  |  Temp: "+temp+" C  -> Mode: Eco Heat");
            }
            else if(temp > 22){
                System.out.println("Season: Winter  |  Temp: "+temp+" C  -> Mode: Fan Only");
            }
        }
        sc.close();
    }
}