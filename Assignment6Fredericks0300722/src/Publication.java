/*
 Course: COMP 1123 FA01, 2022
 Assignment 6
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-04-21
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

public class Publication {
    private String title;
    private String journalName;
    private int journalID;
    private String date;

    public Publication(String title, String journalName, int journalID, String date) {
        this.title = title;
        this.journalName = journalName;
        this.journalID = journalID;
        this.date = date;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getJournalName() {
        return journalName;
    }

    public void setJournalName(String journalName) {
        this.journalName = journalName;
    }

    public int getJournalID() {
        return journalID;
    }

    public void setJournalID(int journalID) {
        this.journalID = journalID;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String toString() {
        return "\n\"" + getTitle() + "\" published in " + getJournalName() + " (" + getJournalID() + ")" + " on " + getDate();
    }
}
