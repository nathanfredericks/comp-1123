/*
 Course: COMP 1123 FA01, 2022
 Assignment 6/7
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-03-12
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

public class Player extends Student {
    private int athleticsID;

    public Player(String name, String surname, double accountBalance, int studentID, int athleticsID, String motto) {
        super(name, surname, accountBalance, studentID, motto);
        this.athleticsID = athleticsID;
    }

    public int getAthleticsID() {
        return athleticsID;
    }

    public void setAthleticsID(int athleticsID) {
        this.athleticsID = athleticsID;
    }

    public String toString() {
        String toReturn = super.toString();
        toReturn += "\nAthletics ID: " + getAthleticsID();
        return toReturn;
    }
}
