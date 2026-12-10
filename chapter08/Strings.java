package chapter08;

import java.util.Scanner;

public class Strings {
    public static void main(String[] args) {
        String name = "Akash";
        System.out.println("Name :" + name);

        String city = new String("Pune"); // string object

        //String as an input
        Scanner sc = new Scanner(System.in);
        String contry = sc.nextLine();
        
        
        //String Methods

        System.out.println("Length method :" + name.length()); // length method
        System.out.println("Length method :" + name.charAt(04)); // charAt()

        //indexOf
        String CountryName = "India Is my country";
        System.out.println("Find index of my : " + CountryName.indexOf("my",01)); // indexOf(target, indexfrom)

        // toUpperCase();

        System.out.println("to Upper case :" + name.toUpperCase());
        
        //toLowerCase()
        System.out.println("to lower case :" + name.toLowerCase());

        //contains

        System.out.println("contain : " + CountryName.contains("my"));

        //Start with and EndsWith

        System.out.println("Start With :" + CountryName.startsWith("India"));
        System.out.println("Ends With :" + CountryName.endsWith("India"));

        //String Comparison
        String name1 = "java";
        String name2 = "java";

        System.out.println("Checking for the same strings value : " + name1.equals(name2));

        //String Builder - use to apply the changes in the string at multiple times

        StringBuilder sb = new StringBuilder("Java");

        System.out.println(sb.append(" Programming "));

        System.out.println(sb.insert(0,"Hello "));
        
        System.out.println(sb.delete(0,6));
        
        System.out.println(sb.reverse());
        

    }
}
