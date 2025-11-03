package com.studentapp;

public class Main {

    public static void main(String[] args) {
        System.out.println("********** Student Management System **********");
        System.out.println("**********         Welcome           **********");

        Student s1;
        s1 = new Student("Shouvik" , 26 , "S-001");
        s1.enrollCourse("Java");
        s1.enrollCourse("DSA");
        s1.enrollCourse("DevOps");
        s1.enrollCourse("C_Sharp");
        s1.printStudentInfo();

        Student s2;
        s2 = new Student("Kona" , 23 , "S-002");
        s2.enrollCourse("Java");
        s2.printStudentInfo();

        Student s3;
        s3 = new Student("Jatin" , 34 , "S-003");
        s3.enrollCourse("DevOps");
        s3.printStudentInfo();
    }




}
