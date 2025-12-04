/*
 Course: COMP 1123 FA01, 2022
 Assignment 6
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-04-21
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

public class Student extends Person {
    private int studentID;

    public Student(String firstName, String lastName, int age, Address address, int studentID) {
        super(firstName, lastName, age, address);
        this.studentID = studentID;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    @Override
    public String toString() {
        return super.toString() + "\nStudent ID: " + getStudentID();
    }
}
