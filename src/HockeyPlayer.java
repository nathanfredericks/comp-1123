/*
 Course: COMP 1123 FA01, 2022
 Assignment 6/7
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-03-12
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

public class HockeyPlayer extends Player {
    private final int number;
    private final char position;
    protected enum ShootDirection {left, right};
    private final ShootDirection shootDirection;

    public HockeyPlayer(String name, String surname, double accountBalance, int studentID, int athleticsID, char position, int number, ShootDirection shootDirection, String motto) {
        super(name, surname, accountBalance, studentID, athleticsID, motto);
        this.number = number;
        this.position = position;
        this.shootDirection = shootDirection;
    }

    private String getShootDirection() {
        String toReturn = "";
        switch (shootDirection) {
            case left -> toReturn = "left";
            case right -> toReturn = "right";
        }
        return toReturn;
    }

    @Override
    public String toString() {
        String toReturn = super.toString();
        toReturn += "\nNumber: " + number;
        toReturn += "\nPosition: " + position;
        toReturn += "\nShoots " + getShootDirection();
        return toReturn;
    }
}
