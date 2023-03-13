/*
 Course: COMP 1123 FA01, 2022
 Assignment 6/7
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-03-12
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

import java.text.NumberFormat;

public class Student {
    private final String name;
    private final String surname;
    private final double accountBalance;
    private final int studentID;
    private final String motto;

    public Student(String name, String surname, double accountBalance, int studentID, String motto) {
        this.name = name;
        this.surname = surname;
        this.accountBalance = accountBalance;
        this.studentID = studentID;
        this.motto = motto;
    }

    protected static String getYearsServed(int yearsServed) {
        return yearsServed + " " + (yearsServed == 1 ? "year" : "years");
    }

    public String toString() {
        String toReturn = "";
        NumberFormat nf = NumberFormat.getCurrencyInstance();
        toReturn += name + " " + surname + " (" + studentID + ") has balance " + nf.format(accountBalance) + "\n" + motto;
        return toReturn;
    }
}
