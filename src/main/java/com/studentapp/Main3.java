package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main3 {
   public static List<Student> studentList;

    public static void main(String[] args) {
        System.out.println("********** Student Management System **********");
        System.out.println("**********         Welcome           **********");

        studentList = new ArrayList<>();

        Student s1;
        s1 = new Student("Shouvik" , 26 , "S-001");
        s1.enrollCourse("Java");
        s1.enrollCourse("DSA");
        s1.enrollCourse("DevOps");
        s1.enrollCourse("C_Sharp");


        Student s2;
        s2 = new Student("Kona" , 23 , "S-002");
        s2.enrollCourse("Java");

        Student s3;
        s3 = new Student("Jatin" , 34 , "S-003");
        s3.enrollCourse("DevOps");

        Student s4;
        s4 = new Student("Henry" , 24 , "S-004");
        s4.enrollCourse("DevOps");

        studentList.add(s1);
        studentList.add(s2);
        studentList.add(s3);
        studentList.add(s4);

        Student result = findStudentById("S-003");
        if( result !=null )
              result.printStudentInfo();

        sortByName();
        System.out.println(studentList);
    }


    public static Student findStudentById( String studentId ){

     Student result = null;
     try {
         result = studentList
                 .stream()
                 .filter(x -> x.getStudentId().equalsIgnoreCase(studentId))
                 .findFirst()
                 .orElseThrow(() -> new RuntimeException("No Data Found !!!"));
     }
     catch (Exception e){
         System.err.println("Student with Id " +studentId+" Not Found. ");
     }

     return result;

    }

    public static void sortByName(){

        Comparator<Student> studentComparator = (o1,o2) -> o1.getName().compareTo(o2.getName());

//        Comparator<Student> studentComparator = new Comparator<Student>() {
//            @Override
//            public int compare(Student o1, Student o2) {
//                return o1.getName().compareTo( o2.getName() );
//            }
//        };

        Collections.sort(studentList, studentComparator);



    }


}
