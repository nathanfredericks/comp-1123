/*
 Course: COMP 1123 FA01, 2022
 Assignment 1, Question 1
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-01-18
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

import java.util.Scanner;

public class Assignment1aFredericks0300722 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("How are you feeling today?");
        String word = scan.nextLine();
        System.out.println("Well I'm feeling " + word.toUpperCase());
        System.out.println("Frank is feeling " + word.replace('a', 'x').replace('A', 'x'));
        System.out.println("Lana is feeling " + word.substring(0, 3));
        System.out.println("Ella is feeling " + word.charAt(0));
        System.out.println("And, well, Neil is feeling " + word.substring(3) + word.substring(0, 3));
    }
}
