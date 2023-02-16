/*
 Course: COMP 1123 FA01, 2022
 Assignment 3
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-02-12
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/
import java.util.ArrayList;
import java.util.Scanner;

class Professor {
    private String firstName, lastName;
    private int age;
    private boolean tenured;

    public Professor(String firstName, String lastName, int age, boolean tenured) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.tenured = tenured;
    }

    // GETTERS
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getAge() { return age; }
    public boolean getTenured() { return tenured; }

    // SETTERS
    public void setFirstName(String newFirstName) { firstName = newFirstName; }
    public void setLastName(String newLastName) { lastName = newLastName; }
    public void setAge(int newAge) { age = newAge; }
    public void setTenured(boolean newTenured) { tenured = newTenured; }

    public String toString() {
        return "Name: " + firstName + " " + lastName + ", age: " + age + ", " + (tenured ? "tenured" : "not tenured");
    }
}

class Assignment3Fredericks0300722 {
    public static ArrayList<Professor> fillFaculty() {
        ArrayList<Professor> faculty = new ArrayList<>();
        while (true) {
            System.out.println("Please fill in faculty info, enter \"stop\" to stop");
            System.out.println("Enter first name (\"stop\" to exit)");
            Scanner scan = new Scanner(System.in);
            String firstName = scan.nextLine();
            if (firstName.equals("stop")) {
                break;
            }
            System.out.println("Enter last name");
            String lastName = scan.nextLine();
            System.out.println("Enter age");
            String ageStr = scan.nextLine();
            int age = Integer.parseInt(ageStr);
            System.out.println("Tenured? t or n");
            String tenuredStr = scan.nextLine();
            boolean tenured = tenuredStr.equals("t");
            Professor professor = new Professor(firstName, lastName, age, tenured);
            faculty.add(professor);
        }
        return faculty;
    }

    public static void printGroup(ArrayList<Professor> professors, String groupName) {
        System.out.println(groupName);
        for (Professor professor : professors) {
            System.out.println(professor);
        }
    }

    public static ArrayList<Professor> fillHiringCommittee(ArrayList<Professor> professors) {
        ArrayList<Professor> hiringCommittee = new ArrayList<>();
        for (Professor professor : professors) {
            if (professor.getTenured()) {
                hiringCommittee.add(professor);
            }
        }
        return hiringCommittee;
    }

    public static void main(String[] args) {
        ArrayList<Professor> faculty = fillFaculty();
        printGroup(faculty, "Current Faculty");
        ArrayList<Professor> hiringCommittee = fillHiringCommittee(faculty);
        printGroup(hiringCommittee, "Current Hiring Committee");
    }
}