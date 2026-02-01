package com.re.class_method;

public class Student {
    public static String SCHOOL_NAME = "PTIT";

    public static void changeSchoolName(String newName) {
        Student.SCHOOL_NAME = newName;
    }

    public static void main(String[] args) {
        System.out.println("Original school name is: " + Student.SCHOOL_NAME);
        Student.changeSchoolName("Buu chinh vien thong");
        System.out.println("After changing, school name is: " + Student.SCHOOL_NAME);
    }
}
