package Day_5;


// 7. Stock Price Single Buy-Then-Sell Best Profit
// Scenario
// Investor Neha reviews daily share prices across 6 trading days ([70, 15, 50, 30, 65, 40]). She may buy on one day 
// and sell strictly on a later day to earn the largest single-trade profit possible (or 0 if prices only drop).
// Track the lowest buying price seen so far as you step forward and compare today's potential sale profit against 
// the best seen.
// 1. Buy Before Sell: Always update minimum price seen strictly up to today.
// 2. Output: Print best profit and buy/sell prices.
// Problem Requirement
// Find the maximum profit from one buy followed by one later sell across 6 daily prices.
// Sample Input
// Daily Prices (Rs): [70, 15, 50, 30, 65, 40]
// Sample Output
// Best Trade Profit: Rs 50 (Buy @ Rs 15, Sell @ Rs 65)

import java.util.*;
public class Sell_buy_stock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Stock prices of 6 days: ");
        int[] arr = new int[6];
        for(int i=0;i<6;i++) arr[i] = sc.nextInt();

        int max_profit = 0;
        int buy = 0;
        int sell = 0;

        for(int i=0;i<5;i++){
            for(int j=i+1;j<6;j++){
                int profit = arr[j]-arr[i];
                if(max_profit < profit){
                    max_profit = profit;
                    buy = arr[i];
                    sell = arr[j];
                }
            }
        }
        System.out.printf("Best Trade Profit: Rs %d (Buy @ Rs %d, Sell @ Rs %d\n",max_profit,buy,sell);
        sc.close();
    }
}
