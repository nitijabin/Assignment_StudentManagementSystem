package com.studentapp;

import java.util.Scanner;

public class EnrollStudent {

    public static void enrollStudent(Scanner scanner) {
        ValidateStudentData validateStudentData = new ValidateStudentData();
        System.out.println("Enter student name: ");
        String name;
        do {
             name =scanner.next();
            if (!validateStudentData.validateName(name))
                System.out.println("Invalid Name. Please enter only alphabet.");
        }while(!validateStudentData.validateName(name));

        System.out.println("Enter student age: ");
        int age;
        do {
            age = scanner.nextInt();
            if (!validateStudentData.validateAge(age))
                System.out.println("Invalid age. Please enter age between 19 to 35.");
        } while (!validateStudentData.validateAge(age));

        System.out.println("Enter student ID (format 'S-01'): ");
        String id;
        do {
            id = scanner.next();
        } while (!validateStudentData.validateStudentId(id));

        Student s1 = new Student(name, age, id);
        Main.studentList.add(s1);

        while (true) {
            System.out.println("Enter student course to be enrolled from this list 'Java', 'Python', 'DevOps'...else enter 'Done' to exit. ");
            String course = scanner.next();
            if (course.equalsIgnoreCase("Done")) {
                break;
            }
            s1.enrollCourse(course);
        }
        s1.printStudentInfo();
    }
}
