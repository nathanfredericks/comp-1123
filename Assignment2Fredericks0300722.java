/*
 Course: COMP 1123 FA01, 2022
 Assignment 2
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-02-01
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/
import java.text.DecimalFormat;

class BlanketLadder {
    private int height;
    private int width;
    private int numOfRungs;
    private String colour;

    public BlanketLadder(int h, int w, int r, String c) {
        height = h;
        width = w;
        numOfRungs = r;
        colour = c;
    }

    // GETTERS
    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public int getNumOfRungs() {
        return numOfRungs;
    }

    public String getColour() {
        return colour;
    }

    // SETTERS
    public void setHeight(int h) {
        height = h;
    }

    public void setWidth(int w) {
        width = w;
    }

    public void setNumOfRungs(int r) {
        numOfRungs = r;
    }

    public void setColour(String c) {
        colour = c;
    }

    public double spaceBetweenRungs() {
        return (double) height / numOfRungs;
    }

    public String toString() {
        return "This blanket ladder is " + colour + ", " + height + "cm high and " + width + "cm wide. It has " + numOfRungs + " rungs.";
    }
}

public class Assignment2Fredericks0300722 {
    public static void main(String[] args) {
        BlanketLadder ladder1 = new BlanketLadder(200, 40, 3, "brown");
        System.out.println(ladder1);
        BlanketLadder ladder2 = new BlanketLadder(305, 50, 4, "grey");
        System.out.println(ladder2);
        DecimalFormat df = new DecimalFormat("#.##");
        System.out.println("The distance between rungs for the " + ladder1.getColour() + " blanket ladder is " + df.format(ladder1.spaceBetweenRungs()) + "cm");
        System.out.println("The distance between rungs for the " + ladder2.getColour() + " blanket ladder is " + df.format(ladder2.spaceBetweenRungs()) + "cm");
        ladder1.setColour("pink");
        ladder2.setWidth(68);
        System.out.println(ladder1);
        System.out.println(ladder2);
    }
}
