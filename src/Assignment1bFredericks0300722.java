/*
 Course: COMP 1123 FA01, 2022
 Assignment 1, Question 2
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-01-18
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

import java.util.Scanner;

public class Assignment1bFredericks0300722 {
    public static void main(String[] args) {
        System.out.println("Please enter a number between 1 and 10");
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        System.out.println("I will perform some mathematical operations on your number");
        System.out.println("Your new number is " + (Math.sqrt(num) * Math.PI) * Math.pow(num, num));
    }
}
