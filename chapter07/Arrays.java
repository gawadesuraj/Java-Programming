package chapter07;

import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
        int []marks = {100, 21, 54, 12, 21};

        // int[] numbers = new int[8];

        //access of marks in array 

        // System.out.println("marks 00 -> " + marks[00]);
        // System.out.println("marks 01-> " + marks[01]);
        // System.out.println("marks 02-> " + marks[02]);
        // System.out.println("marks 03-> " + marks[03]);
        // System.out.println("marks 04-> " + marks[04]);
        for(int i = 0; i < marks.length; i++){
             System.out.println("marks " + i + " -> " + marks[i]);
        }

        //Array input

        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[8];

        for(int i = 0; i < numbers.length; i++){
            System.out.println("Enter Array at index " + i + ": ");
            numbers[i] = sc.nextInt();
        }
        for(int i = 0; i < numbers.length; i++){
            System.out.println(i + " : " + numbers[i]);
        }



    }
}
