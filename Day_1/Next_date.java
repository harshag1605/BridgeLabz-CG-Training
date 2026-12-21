package Day_1;
// 3. Calendar Next-Day Date Rollover Calculator
// Scenario
// Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date 
// will be from any given day, month, and year—correctly rolling over 30-day months, 31-day months, 
// leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.
// Compute tomorrow's exact date starting from 28-02-2024 and verify it rolls smoothly to 29-02-2024.
// Month Length Rule: Handle 31-day months, 30-day months, and leap-aware February.
// Year Rollover: December 31 moves to 01-01 of (year + 1).
// Problem Requirement
// Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover.
// Sample Input
// Current Date: 28-02-2024
// Sample Output
// Next Date: 29-02-2024

import java.util.*;

public class Next_date{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Date: ");
        int date = sc.nextInt();

        System.out.println("Enter Month: ");
        int month = sc.nextInt();

        System.out.println("Enter Year: ");
        int year = sc.nextInt();

        int days = 30;

        if(month==1 || month==3 || month==5 || month==7 || month==8 || month==10 || month==12){
            days = 31;
        }
        else if(month == 2){
            if((year%400 == 0) || (year%4 == 0 && year%100 != 0)){
                days = 29;
            }
            else days = 28;
        }
        
        if(date < days){
            date++;
        }
        else{
            date = 1;
            if(month < 12) month++;
            else {
                month = 1;
                year++;
            }
        }

        System.out.println(date+"-"+month+"-"+year);

        sc.close();
    }
}