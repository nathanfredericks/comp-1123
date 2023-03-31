/*
 Course: COMP 1123 FA01, 2022
 Assignment 7/8
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-03-12
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

public class HockeyPlayer extends Player {
    private String shootDirection;

    public HockeyPlayer(String name, String surname, double accountBalance, int studentID, int athleticsID, char position, int number, String shootDirection, String motto) {
        super(name, surname, accountBalance, studentID, athleticsID, position, number, motto);
        this.shootDirection = shootDirection;
    }

    public String getShootDirection() {
        return shootDirection;
    }

    public void setShootDirection(String shootDirection) {
        this.shootDirection = shootDirection;
    }

    @Override
    public String toString() {
        String toReturn = super.toString();
        toReturn += "\nShoots " + getShootDirection();
        return toReturn;
    }
}
