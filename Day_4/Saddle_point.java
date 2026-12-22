package Day_4;

// 3. Terrain Map Saddle-Point Lookout Spotter
// Scenario
// Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point 
// that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
// Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
// 1. Dual Condition: Cell must be minimum in its row and maximum in its column.
// 2. Output: Print the value and 1-based row/column position.
// Problem Requirement
// Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
// Sample Input
// Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
// Sample Output
// Saddle Point: 15 at (Row 3, Col 1)

import java.util.*;

public class Saddle_point {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the values of the matrix (3x3): ");
        int[][] arr = new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr[i][j] = sc.nextInt();
            }
        }

        int min_col = 0;
        boolean found = false;
        for(int i=0;i<3;i++){
            min_col = 0;
            for(int j=1;j<3;j++){
                if(arr[i][j] < arr[i][min_col]){
                    min_col = j;
                }
            }
            boolean flag = true;
            for(int m=0;m<3;m++){
                if(arr[m][min_col] > arr[i][min_col]){
                    flag = false;
                    break;
                }
            }
            if(flag){
                System.out.printf("Saddle Point: %d at (Row %d, Col %d)\n",arr[i][min_col],i+1,min_col+1);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("No Saddle Point found");
        }
    }
}
