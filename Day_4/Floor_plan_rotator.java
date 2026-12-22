package Day_4;

// 2. Grid 90-Degree Clockwise Floor Plan Rotator
// Scenario
// Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise 
// so the top entrance faces right instead.
// Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation 
// in place.
// 1. Two-Step Rotation: First flip across main diagonal, then reverse each row left to right.
// 2. Print: Display all 3 rotated rows.
// Problem Requirement
// Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.
// Sample Input
// Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Sample Output
// Rotated 90 Clockwise:
// [7, 4, 1]
// [8, 5, 2]
// [9, 6, 3]

import java.util.*;

public class Floor_plan_rotator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the values of the matrix (3x3): ");
        int[][] arr = new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr[i][j] = sc.nextInt();
            }
        }

        int res[][] = new int[3][3];
        int t = 0;
        int r = 2;

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                res[t][r] = arr[i][j];
                t++;
            }
            t = 0;
            r--;
        }
        System.out.println("Rotated 90 Clockwise: ");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(res[i][j]+" ");
            }
            System.out.println();
        }
    }
}
