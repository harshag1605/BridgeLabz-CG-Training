package Day_5;

// 6. Grid Row-Zero Cleaner (Without Chain Reaction)
// Scenario
// At GridLogic, a 3-by-3 status sheet ([[1,1,1],[1,0,1],[1,1,1]]) flags failed sectors using 0. Whenever a 0 appears, 
// its entire row and entire column must turn to 0—careful not to turn the whole sheet into zeros accidentally 
// while sweeping!
// First record which rows and columns hold an original 0, then apply the zeroing cleanly in a second pass.
// 1. Two-Pass Rule: Record zero rows and zero columns separately before overwriting.
// 2. Print: Display all 3 updated rows.
// Problem Requirement
// Zero out every row and column containing an original 0 inside a 3-by-3 grid without cascading.
// Sample Input
// Grid: [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
// Sample Output
// [1, 0, 1]
// [0, 0, 0]
// [1, 0, 1]

import java.util.*;
public class Grid_row_zero_cleaner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of matrix(3x3): ");
        int[][] mat = new int[3][3];
        boolean[] row = new boolean[3];
        boolean[] col = new boolean[3];

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                mat[i][j] = sc.nextInt();
                if(mat[i][j] == 0){
                    row[i] = true;
                    col[j] = true;
                }
            }
        }

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(row[i] == true || col[j] == true){
                    mat[i][j] = 0;
                }
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
