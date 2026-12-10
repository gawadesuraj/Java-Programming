package chapter07;

import java.util.Scanner;

public class TwoDArray {
    public static void main(String args[]){
        

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Row Size :");
        int row = sc.nextInt();

        System.out.print("Enter Col Size :");
        int col = sc.nextInt();

        int[][] matrix = new int[row][col];

        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                System.out.print("Enter Value at " + i + " * " + j + " : ");
                matrix[i][j] = sc.nextInt();
            }
        }

        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                System.out.print(" "+ matrix[i][j] + " ");
            }
            System.out.print("\n");
        }
    }
}
