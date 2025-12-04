package Assignment4Fredericks0300722;/*
 Course: COMP 1123 FA01, 2022
 Assignment 4
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-02-16
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

public class Player {

    String surname;
    char position;
    int number, goals, assists;

    public Player(String s, char p, int n, int g, int a) {
        surname = s;
        position = p;
        number = n;
        goals = g;
        assists = a;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String s) {
        surname = s;
    }

    public char getPosition() {
        return position;
    }

    public void setPosition(char p) {
        position = p;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int n) {
        number = n;
    }

    public int getGoals() {
        return goals;
    }

    public void setGoals(int n) {
        goals = n;
    }

    public int getAssists() {
        return assists;
    }

    public void setAssists(int n) {
        assists = n;
    }

    public String toString() {
        return surname + ", Number " + number + ", Position: " + position + ", Points: " + this.getTotalPoints();
    }

    public int getTotalPoints() {
        return goals + assists;
    }

}
