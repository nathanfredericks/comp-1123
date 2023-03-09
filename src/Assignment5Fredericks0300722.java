/*
 Course: COMP 1123 FA01, 2022
 Assignment 5
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-03-07
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

import java.util.Scanner;

public class Assignment5Fredericks0300722 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter integer array size");
        int integerSize = scan.nextInt();
        System.out.println("Please enter double array size");
        int doubleSize = scan.nextInt();
        System.out.println("Please enter String array size");
        int stringSize = scan.nextInt();
        System.out.println("Please enter character array size");
        int characterSize = scan.nextInt();
        MyArrays myArrays = new MyArrays(integerSize, doubleSize, stringSize, characterSize);
        myArrays.fillRandomInts(0, 10);
        myArrays.fillRandomDoubles();
        myArrays.fillStrings("Hi Kayla!");
        myArrays.fillCharacters();
        System.out.println(myArrays);
    }
}
