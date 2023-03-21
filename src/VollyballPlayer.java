/*
 Course: COMP 1123 FA01, 2022
 Assignment 7/8
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-03-12
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

public class VollyballPlayer extends Player {
    private int number;
    private char position;
    private int spikes;

    public VollyballPlayer(String name, String surname, double accountBalance, int studentID, int athleticsID, char position, int number, int spikes, String motto) {
        super(name, surname, accountBalance, studentID, athleticsID, motto);
        this.number = number;
        this.position = position;
        this.spikes = spikes;
    }

    public int getNumber() {
        return number;
    }

    public char getPosition() {
        return position;
    }

    public int getSpikes() {
        return spikes;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setPosition(char position) {
        this.position = position;
    }

    public void setSpikes(int spikes) {
        this.spikes = spikes;
    }

    @Override
    public String toString() {
        String toReturn = super.toString();
        toReturn += "\nNumber: " + number;
        toReturn += "\nPosition: " + position;
        toReturn += "\nSpike count: " + spikes;
        return toReturn;
    }
}
