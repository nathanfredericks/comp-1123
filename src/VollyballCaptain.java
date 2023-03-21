/*
 Course: COMP 1123 FA01, 2022
 Assignment 6/7
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-03-12
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

public class VollyballCaptain extends VollyballPlayer {
    private int yearsServed;

    public VollyballCaptain(String name, String surname, double accountBalance, int studentID, int athleticsID, char position, int number, int spikes, int yearsServed, String motto) {
        super(name, surname, accountBalance, studentID, athleticsID, position, number, spikes, motto);
        this.yearsServed = yearsServed;
    }

    public int getYearsServed() {
        return yearsServed;
    }

    public void setYearsServed(int yearsServed) {
        this.yearsServed = yearsServed;
    }

    @Override
    public String toString() {
        String toReturn = super.toString();
        toReturn += "\nHas served: " + formatYearsServed(getYearsServed()) + " as captain";
        return toReturn;
    }
}
