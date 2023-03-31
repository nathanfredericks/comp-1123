/*
 Course: COMP 1123 FA01, 2022
 Assignment 7/8
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-03-12
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

public abstract class Player extends Student {
    private int number;
    private char position;
    private int athleticsID;

    public Player(String name, String surname, double accountBalance, int studentID, int athleticsID, char position, int number, String motto) {
        super(name, surname, accountBalance, studentID, motto);
        this.number = number;
        this.position = position;
        this.athleticsID = athleticsID;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public char getPosition() {
        return position;
    }

    public void setPosition(char position) {
        this.position = position;
    }

    public int getAthleticsID() {
        return athleticsID;
    }

    public void setAthleticsID(int athleticsID) {
        this.athleticsID = athleticsID;
    }

    @Override
    public String toString() {
        String toReturn = super.toString();
        toReturn += "\nAthletics ID: " + getAthleticsID();
        toReturn += "\nNumber: " + getNumber();
        toReturn += "\nPosition: " + getPosition();
        return toReturn;
    }
}
