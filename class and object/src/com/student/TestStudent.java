package com.student;

public class TestStudent {
    public static void main(String[] args) {
        Student s1 = new Student("Rohan", "AIML", 67, 20);
        System.out.println("The name of the student is: " + s1.Name);
        RegularStudent rs = new RegularStudent("Rohan", "AIML", 57, 20, 99, "SecD703");
        rs.payFee();
        s1.payFee();
    }
}