package com.studentapp;

import java.util.*;

public class Main2 {
   public static List<Student> studentList;

    public static void main(String[] args) {
        System.out.println("********** Student Management System **********");
        System.out.println("**********         Welcome           **********");

        studentList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Your Name :  ");
        String name = scanner.next();
        System.out.println("You have entered Name : "+name);

        System.out.println("Enter Your Age :  ");
        int age = scanner.nextInt();
        System.out.println("Your age is "+age);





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
