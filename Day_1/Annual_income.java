package Day_1;

// Annual Personal Income Tax Progressive Slab Calculator
// Scenario
// At Summit Advisory, tax consultant Priya prepares quick annual tax estimates for salaried clients. 
// Under a four-band progressive schedule, income up to Rs 300000 is tax-free (0%), 
// income between Rs 300001 and Rs 700000 pays 5%, income between Rs 700001 and Rs 1200000 pays 10%, 
// and every Rupee above Rs 1200000 pays 15%.
// A 4% health-and-education cess applies on top of the calculated base tax.
// Compute the exact base tax, 4% cess, total annual tax, and net take-home income for a client earning Rs 1400000.00.
// Progressive Bands: 0-3L @ 0%, 3L-7L @ 5%, 7L-12L @ 10%, >12L @ 15%.
// Cess: Add 4% cess on the computed base tax.
// Report: Print base tax, cess, total tax, and net take-home income.
// Problem Requirement
// Calculate progressive income tax across four slabs, add 4% cess, and report net annual take-home pay.
// Sample Input
// Annual Taxable Income: Rs 1400000.00
// Sample Output
// Base Tax       : Rs 100000.00 Cess (4%)      : Rs 4000.00 Total Tax      : Rs 104000.00 Net Take-Home  : Rs 1296000.00

import java.util.*;

public class Annual_income{
    public static void main(String[] args) {
        System.out.print("Annual Taxable Income: ");
        Scanner sc = new Scanner(System.in);
        double income = sc.nextDouble();
        System.out.println();

        double base = 0;
        if(income > 300000){
            base += (Math.min(income,700000)-300000)*0.05;
        }
        if(income > 700000){
            base += (Math.min(income,1200000)-700000)*0.10;
        }
        if(income > 1200000){
            base += (income-1200000)*0.15;
        }

        double cess = base*0.04;
        double total_tax = cess+base;
        double take_home = income-total_tax;

        System.out.println("Base Tax: "+ base);
        System.out.println("Cess(4%): "+ cess);
        System.out.println("Total tax: "+ total_tax);
        System.out.println("Take home: "+ take_home);

        sc.close();
    }
}