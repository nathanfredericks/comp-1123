/*
 Course: COMP 1123 FA01, 2022
 Assignment 6
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-04-21
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

public class Persons {
    public static void main(String[] args) {
        Address address1 = new Address(1, "One Street", "Town 1", "A0A 0A0");
        Address address2 = new Address(2, "Two Street", "Town 2", "A0A 0A0");
        Address address3 = new Address(3, "Three Street", "Town 3", "A0A 0A0");
        Address address4 = new Address(4, "Four Street", "Town 4", "A0A 0A0");
        Address address5 = new Address(5, "Five Street", "Town 5", "A0A 0A0");
        Publication publication1 = new Publication("Example", "Example", 1, "January 1, 1970");
        Publication publication2 = new Publication("Example", "Example", 2, "January 1, 1970");
        Job job1 = new Job("Job 1", 10000);
        Job job2 = new Job("Job 2", 15000);
        Job job3 = new Job("Job 3", 20000);
        Employee employee1 = new Employee("John", "Doe", 50, address1, new Job[]{job1, job2, job3});
        Employee employee2 = new Employee("Jane", "Doe", 50, address2, new Job[]{job2, job3, job1});
        Student student1 = new Student("Johnny", "Appleseed", 25, address3, 40000000);
        Person person1 = new Person("Jake", "Adams", 20, address4);
        GraduateStudent gradStudent1 = new GraduateStudent("Joe", "Smith", 26, address5, 40000001, new Publication[]{publication1, publication2});
        System.out.println(employee1 + "\n");
        System.out.println(employee2 + "\n");
        System.out.println(student1 + "\n");
        System.out.println(person1 + "\n");
        System.out.println(gradStudent1);
    }
}
