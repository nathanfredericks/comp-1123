/*
 Course: COMP 1123 FA01, 2022
 Assignment 6/7
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-03-12
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

public class StudentUnionSecretary extends StudentUnionMember {
    private final int yearsServed;

    public StudentUnionSecretary(String name, String surname, double accountBalance, int studentID, int unionID, int yearsServed, String motto) {
        super(name, surname, accountBalance, studentID, unionID, motto);
        this.yearsServed = yearsServed;
    }

    @Override
    public String toString() {
        String toReturn = super.toString();
        toReturn += "\nHas managed accounts for: " + getYearsServed(yearsServed);
        return toReturn;
    }
}
