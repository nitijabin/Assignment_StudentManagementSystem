package com.studentapp;

public class PrintAllStudentData {

   public static void printAllStudentData() {
        if(!Main.studentList.isEmpty()) {
            System.out.println("===========Showing all the student information===========");
            for (Student s : Main.studentList) {
                s.printStudentInfo();
            }
            System.out.println("======================");
        }else{
            System.err.println("Student list is empty.");
        }
    }
}
