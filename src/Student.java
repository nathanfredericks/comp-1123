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
    private String name;
    private String surname;
    private double accountBalance;
    private int studentID;
    private String motto;

    public Student(String name, String surname, double accountBalance, int studentID, String motto) {
        this.name = name;
        this.surname = surname;
        this.accountBalance = accountBalance;
        this.studentID = studentID;
        this.motto = motto;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public int getStudentID() {
        return studentID;
    }

    public String getMotto() {
        return motto;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public void setMotto(String motto) {
        this.motto = motto;
    }

    protected static String formatYearsServed(int yearsServed) {
        return yearsServed + " " + (yearsServed == 1 ? "year" : "years");
    }

    public String toString() {
        String toReturn = "";
        NumberFormat nf = NumberFormat.getCurrencyInstance();
        toReturn += getName() + " " + getSurname() + " (" + getStudentID() + ") has balance " + nf.format(getAccountBalance()) + "\n" + getMotto();
        return toReturn;
    }
}
