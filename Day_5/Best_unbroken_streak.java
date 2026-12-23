package Day_5;

// 5. Daily Profit Best Unbroken Streak Total
// Scenario
// Shop owner Harish records daily net profit/loss across 8 bumpy days: [-2, 1, -3, 4, -1, 2, 1, -5] hundreds. 
// He wants to know the highest combined total earned across any single unbroken run of consecutive days.
// Track current streak sum resetting to current day whenever adding yesterday makes things worse, 
// keeping the all-time best streak seen.
// 1. Extend or Restart: Choose max(current day alone, running streak + current day).
// 2. Peak Total: Save and print the maximum unbroken streak total.
// Problem Requirement
// Find the largest sum earned across any contiguous stretch of daily profit/loss entries.
// Sample Input
// Daily Profit/Loss: [-2, 1, -3, 4, -1, 2, 1, -5]
// Sample Output
// Best Unbroken Streak Total: 6

import java.util.*;
public class Best_unbroken_streak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the values of array of size 8: ");
        int[] arr = new int[8];
        for(int i=0;i<8;i++){
            arr[i] = sc.nextInt();
        }

        int max_sum = 0;
        int curr = 0;

        for(int i=0;i<8;i++){
            curr += arr[i];
            if(curr < 0){
                curr = 0;
            }
            max_sum = Math.max(max_sum,curr);
        }
        System.out.printf("Best Unbroken Streak Total: %d\n",max_sum);
        sc.close();
    }
}
