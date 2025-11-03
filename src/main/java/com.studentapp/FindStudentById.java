package com.studentapp;

import java.util.Scanner;

public class FindStudentById {

    public static void findStudentById(Scanner scanner) {
        ValidateStudentData validateStudentData = new ValidateStudentData();
        System.out.println("=======Enter the student id to search=======");
        System.out.println("Enter student ID (format 'S-01'): ");
        String id = null;
        do {
            id = scanner.next();
        } while (!validateStudentData.validateStudentId(id));

        if (Main.studentList == null || Main.studentList.isEmpty()) {
            System.err.println("No students available to search.");
            return;
        }

        final String searchId = id;
        Student foundStudent = null;
        try {
            foundStudent =
                    Main.studentList.stream().filter(s -> s.getStudentId().equalsIgnoreCase(searchId)).findFirst().orElseThrow(() -> new RuntimeException("No data found!!!"));
            foundStudent.printStudentInfo();
        } catch (RuntimeException e) {
            System.err.println("Student with Id " + id + " not found.");
        }
    }
}
