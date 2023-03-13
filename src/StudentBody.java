/*
 Course: COMP 1123 FA01, 2022
 Assignment 6/7
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-03-12
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

import java.util.ArrayList;

public class StudentBody {
    private final ArrayList<Student> students = new ArrayList<>();

    public StudentBody() {
        this.students.add(new Student("Lila", "Leali", 25.55, 1918181, "There’s only one way to find out"));
        this.students.add(new StudentUnionMember("Gilly", "Simpson", 12.22, 1918182, 13811, "I am your representative"));
        this.students.add(new StudentUnionPresident("Aaron", "Giles", 53.22, 1918183, 12121, 2, "I am your representative"));
        this.students.add(new StudentUnionSecretary("Billy", "Simms", 99.22, 1918184, 41121, 1, "I am your representative"));
        this.students.add(new StudentUnionSecretary("Jieshan", "Zhang", 221.42, 1918185, 41128, 2, "I am your representative"));
        this.students.add(new HockeyPlayer("Neil", "Kirkpatrick", 20000.00, 1918186, 12345, 'C', 21, HockeyPlayer.ShootDirection.right, "All for Acadia"));
        this.students.add(new HockeyPlayer("Rick", "Andersson", 5.00, 1918187, 54321, 'D', 18, HockeyPlayer.ShootDirection.left, "All for Acadia"));
        this.students.add(new VollyballPlayer("Anna", "Bethany", 13211.00, 1918188, 28154, 'S', 8, 44, "V is for volleyball"));
        this.students.add(new VollyballCaptain("Kendra", "Tennerson", 2589.11, 1918190, 28154, 'S', 8, 44, 2, "L is for leadership"));
    }

    public void printStudents() {
        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i));
            if (i != students.size() - 1) {
                System.out.println();
            }
        }
    }
}
