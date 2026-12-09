package chapter05;

import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your name :");

        String name = sc.nextLine();

        System.out.println("Your entered words are : " + name);

        System.out.println("Enter Your age(only in number):");
        int age = sc.nextInt();
        System.out.println("Your entered words are : " + age);
    }
}
