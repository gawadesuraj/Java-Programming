package chapter06;

import java.util.Scanner;

public class Methods {

    static void Welcome(String name){
        System.out.println("Welcome in java programming course " + "\""+ name + "\"");
    }

    static int Add(int num1, double num2){
        return (int) (num1 + num2);
    }
    public static void main(String[] args) {
       // Welcome("Akash");
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        double num2 = sc.nextDouble();

        int addition = Add(num1, num2);
        System.out.println("Addition of " + num1 + "+" + num2 + "=" +addition);

    }
}
