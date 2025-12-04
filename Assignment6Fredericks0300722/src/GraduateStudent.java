/*
 Course: COMP 1123 FA01, 2022
 Assignment 6
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-04-21
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

public class GraduateStudent extends Student {
    private Publication[] publications;

    public GraduateStudent(String firstName, String lastName, int age, Address address, int studentID, Publication[] publications) {
        super(firstName, lastName, age, address, studentID);
        this.publications = publications;
    }

    public Publication[] getPublications() {
        return publications;
    }

    public void setPublications(Publication[] publications) {
        this.publications = publications;
    }

    @Override
    public String toString() {
        String toReturn = super.toString();
        toReturn += "\nPublications:";
        for (Publication publication : getPublications()) {
            toReturn += publication;
        }
        return toReturn;
    }
}
