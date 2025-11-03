package com.studentapp;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static  List<Student> studentList;
    public static void main(String[] args) {

        studentList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        while(true) {
            System.out.println("**********Welcome to the student registration system!!**********");
            System.out.println("Enter an option.");
            System.out.println("1. Register a Student.");
            System.out.println("2. Find Student with studentId");
            System.out.println("3. List All Student Information.");
            System.out.println("4. List Student Information in Sorted Order.");
            System.out.println("5. Exit. \n");
            int option = scanner.nextInt();
            switch (option) {
                case 1:
                    EnrollStudent.enrollStudent(scanner);
                    break;
                case 2:
                    FindStudentById.findStudentById(scanner);
                    break;
                case 3:
                    PrintAllStudentData.printAllStudentData();
                    break;
                case 4:
                    SortByStudenetName.sortBYStudentName();
                    break;
                case 5:
                    Exit();
                    break;
                case 6:
                default:
                    System.out.println("You have entered a wrong selection.");
            }
        }
    }

    private static void Exit() {
        System.exit(0);
    }
}