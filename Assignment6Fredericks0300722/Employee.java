/*
 Course: COMP 1123 FA01, 2022
 Assignment 6
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-04-21
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

public class Employee extends Person {
    private Job[] pastJobs;

    public Employee(String firstName, String lastName, int age, Address address, Job[] pastJobs) {
        super(firstName, lastName, age, address);
        this.pastJobs = pastJobs;
    }

    public Job[] getPastJobs() {
        return pastJobs;
    }

    public void setPastJobs(Job[] pastJobs) {
        this.pastJobs = pastJobs;
    }

    @Override
    public String toString() {
        String toReturn = super.toString();
        toReturn += "\nPast jobs:";
        for (Job job : getPastJobs()) {
            toReturn += job;
        }
        return toReturn;
    }
}
