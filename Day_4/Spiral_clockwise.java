package Day_4;

// 1. Spiral Clockwise 3x3 Warehouse Shelf Walk
// Scenario
// Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly 
// along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, 
// left column bottom-to-top, then the center cell.
// Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
// 1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
// 2. Output: Print all 9 visited bin numbers in spiral order.
// Problem Requirement
// Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
// Sample Input
// 3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Sample Output
// Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]

import java.util.*;

public class Spiral_clockwise {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];

        System.out.println("Enter the values of the matrix (3x3): ");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr[i][j] = sc.nextInt();
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();
        int top = 0;
        int left = 0;
        int right = 2;
        int bottom = 2;
        while(top <= bottom && left <= right){
            for(int j=left;j<=right;j++){
                ans.add(arr[top][j]);
            }
            top++;
            for(int i=top;i<=bottom;i++){
                ans.add(arr[i][right]);
            }
            right--;

            if(top <= bottom){
                for(int i=right;i>=left;i--){
                    ans.add(arr[bottom][i]);
                }
                bottom--;
            }
            if(left <= right){
                for(int i=bottom;i>=top;i--){
                    ans.add(arr[i][left]);
                }
                left++;
            }
        }
        System.out.println("Spiral Order: "+ ans);
    }
}
