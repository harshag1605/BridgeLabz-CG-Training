// 5. Three-Factor Loan Approval Risk Tier Screener
// Scenario
// At ApexCredit Bank, credit officers review three applicant numbers before quoting interest rates: credit score (0-900), 
// annual income, and monthly debt-to-income percentage. 
// Approval rules: score < 600 is Rejected; score 600-749 with debt <= 35% and 
// income >= Rs 400000 is 'Approved (Standard 11.5%)'; score >= 750 with debt <= 40% is 'Approved (Prime 9.0%)'; 
// all other combinations require 'Manual Review'.
// Screen an applicant with score 780, income Rs 900000, and debt ratio 32%.
// 1. Priority Screening: Reject < 600 first; check Prime >= 750 with debt <= 40%; 
// check Standard 600-749 with debt <= 35% and income >= 400000; else Manual Review.
// 2. Verdict: Print full decision label.
// Problem Requirement
// Classify a loan application into Prime, Standard, Manual Review, or Rejected using three financial measures.
// Sample Input
// Credit Score: 780 | Annual Income: Rs 900000 | Debt Ratio: 32%
// Sample Output
// Loan Decision: Approved (Prime 9.0%)

package Day_2;
import java.util.*;

public class Loan_approval{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Credit Score: ");
        double credit_score = sc.nextDouble();

        System.out.println("Enter Annual Income: ");
        double income = sc.nextDouble();

        System.out.println("Enter Debt Ratio: ");
        double debt = sc.nextDouble();

        if(credit_score < 600){
            System.out.println("Loan Decision: Rejected");
        }
        else if((credit_score >= 600 && credit_score <=749) && debt <= 35 && income >= 400000){
            System.out.println("Loan Decision: Approved (Standard 11.5%)");
        }
        else if(credit_score >= 750 && debt <= 40){
            System.out.println("Loan Decision: Approved (Prime 9.0%)");
        }
        else{
            System.out.println("Loan Deciison: Manual Review");
        }
        sc.close();
    }
}