package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

  private String name;
  private int age;
  private String studentId;
  private List<String> courses;

  public Student( String name , int age , String studentId ){

    if(  validateAge(age) && validateName(name) && validateStudentId(studentId) ){
      this.name = name;
      this.age = age;
      this.studentId = studentId;
      this.courses = new ArrayList<>();
    }

  }

  public void enrollCourse( String course ){

  if(validateCourseName(course)) {

    if (!courses.contains(course)) {
      courses.add(course);
      System.out.println("Student is enrolled to " + course + " successfully");
    } else
      System.err.println("Student has already enrolled in the course " + course);
  }

  }

  public void printStudentInfo(){
    System.out.println("======== Student Data ========");
    System.out.println("Student Name : "+this.name);
    System.out.println("Student age : "+this.age);
    System.out.println("Student Id : "+ this.studentId);
    System.out.println("Student Courses : "+courses);

  }


  @Override
  public String toString() {
    return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
  }

  // Validation Methods
  public boolean validateAge( int age ){
    if( age>= 15 && age<=35 )
             return true;
    else{
      System.err.println("Invalid Age !! Student age needs to be between 15 to 35 ");
      return  false;
    }

  }

  public String getName() {
    return name;
  }

  public int getAge() {
    return age;
  }

  public String getStudentId() {
    return studentId;
  }

  public List<String> getCourses() {
    return courses;
  }

  // Name should not be like "Shouvik 123 $##$%"
  public boolean validateName( String name ){
    String namePattern = "^[a-zA-z\\s]+$";
    Pattern validName =  Pattern.compile(namePattern);
    Matcher m = validName.matcher(name);

    if( m.matches() ){
      return true;
    }
    else{
      System.err.println("Enter Alphabets only");
      return false;
    }
  }

  // Format :   S-01  or S-123 or S-5
  public boolean validateStudentId( String studentId ){
    String sIdPattern = "S-[0-9]+$";
    Pattern validSId =  Pattern.compile(sIdPattern);
    Matcher m = validSId.matcher(studentId);

    if( m.matches() ){
      return true;
    }
    else{
      System.err.println("Enter valid studentId only");
      return false;
    }

  }

  public boolean validateCourseName( String course ) {
    if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") ||
            course.equalsIgnoreCase("DevOps"))
      return true;

    else {
      System.err.println("Invalid Course Name . Please enter a course among Java, DSA , Devops");
     return false;
    }
  }

}
