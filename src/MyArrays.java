/*
 Course: COMP 1123 FA01, 2022
 Assignment 5
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-03-07
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

import java.text.DecimalFormat;
import java.util.Random;

public class MyArrays {
    private int[] integers;
    private double[] doubles;
    private String[] strings;
    private char[] characters;

    public MyArrays(int integersSize, int doublesSize, int stringsSize, int charactersSize) {
        integers = new int[integersSize];
        doubles = new double[doublesSize];
        strings = new String[stringsSize];
        characters = new char[charactersSize];
    }

    public int[] getIntegers() {
        return integers;
    }

    public void setIntegers(int[] integers) {
        this.integers = integers;
    }

    public double[] getDoubles() {
        return doubles;
    }

    public void setDoubles(double[] doubles) {
        this.doubles = doubles;
    }

    public String[] getStrings() {
        return strings;
    }

    public void setStrings(String[] strings) {
        this.strings = strings;
    }

    public char[] getCharacters() {
        return characters;
    }

    public void setCharacters(char[] characters) {
        this.characters = characters;
    }

    public void fillRandomInts(int min, int max) {
        Random generator = new Random();
        for (int i = 0; i < integers.length; i++)
        {
            integers[i] = generator.nextInt((max - min) + 1) + min;
        }
    }

    public void fillRandomDoubles() {
        Random generator = new Random();
        for (int i = 0; i < doubles.length; i++)
        {
            doubles[i] = generator.nextDouble();
        }
    }

    public void fillStrings(String word) {
        Random generator = new Random();
        for (int i = 0; i < strings.length; i++)
        {
            strings[i] = word;
        }
    }

    public void fillCharacters() {
        Random generator = new Random();
        for (int i = 0; i < characters.length; i++)
        {
            characters[i] = (char)generator.nextInt(128);
        }
    }

    public int getLargestInt() {
        int largest = 0;
        for (int integer : integers) {
            if (integer > largest) {
                largest = integer;
            }
        }
        return largest;
    }

    public double getLargestDouble() {
        double largest = 0.0;
        for (int i = 0; i < doubles.length; i++)
        {
            if (doubles[i] > largest) {
                largest = doubles[i];
            }
        }
        return largest;
    }

    public void multiply(int factor) {
        for (int i = 0; i < integers.length; i++)
        {
            integers[i] = integers[i] * factor;
        }
        for (int i = 0; i < doubles.length; i++)
        {
            doubles[i] = doubles[i] * factor;
        }
    }

    public String toString() {
        String toReturn = "";
        toReturn += "myInts:\n";
        for (int i = 0; i < integers.length; i++) {
            toReturn += (i + 1) + ": " + integers[i] + " ";
        }
        toReturn += "\nmyDoubles:\n";
        DecimalFormat df = new DecimalFormat("#.###");
        for (int i = 0; i < doubles.length; i++) {
            toReturn += (i + 1) + ": " + df.format(doubles[i]) + " ";
        }
        toReturn += "\nmyStrings:\n";
        for (int i = 0; i < strings.length; i++) {
            toReturn += (i + 1) + ": " + strings[i] + " ";
        }
        toReturn += "\nmyCharacters:\n";
        for (int i = 0; i < characters.length; i++) {
            toReturn += (i + 1) + ": " + characters[i] + " ";
        }
        multiply(4);
        toReturn += "\nmyInts:\n";
        for (int i = 0; i < integers.length; i++) {
            toReturn += (i + 1) + ": " + integers[i] + " ";
        }
        toReturn += "\nmyDoubles:\n";
        for (int i = 0; i < doubles.length; i++) {
            toReturn += (i + 1) + ": " + df.format(doubles[i]) + " ";
        }
        toReturn += "\nmyStrings:\n";
        for (int i = 0; i < strings.length; i++) {
            toReturn += (i + 1) + ": " + strings[i] + " ";
        }
        toReturn += "\nmyCharacters:\n";
        for (int i = 0; i < characters.length; i++) {
            toReturn += (i + 1) + ": " + characters[i] + " ";
        }
        toReturn += "\nThe largest int is " + getLargestInt();
        toReturn += "\nThe largest double is " + getLargestDouble();
        return toReturn;
    }
}
