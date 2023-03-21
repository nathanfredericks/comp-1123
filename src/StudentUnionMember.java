/*
 Course: COMP 1123 FA01, 2022
 Assignment 7/8
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-03-12
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

public class StudentUnionMember extends Student {
    private int unionID;

    public StudentUnionMember(String name, String surname, double accountBalance, int studentID, int unionID, String motto) {
        super(name, surname, accountBalance, studentID, motto);
        this.unionID = unionID;
    }

    public int getUnionID() {
        return unionID;
    }

    public void setUnionID(int unionID) {
        this.unionID = unionID;
    }

    @Override
    public String toString() {
        String toReturn = super.toString();
        toReturn += "\nUnion ID: " + getUnionID();
        return toReturn;
    }
}
