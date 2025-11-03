package com.studentapp;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ValidateStudentData {

    public boolean validateStudentId(String studentId) {
        String studentIdRegex = "S-\\d+$";
        Pattern patternMatch = Pattern.compile(studentIdRegex);
        Matcher matchRegex = patternMatch.matcher(studentId);
        if (matchRegex.matches()) {
            return true;
        } else {
            System.err.println("Invalid student Id. Please enter a valid Id");
            return false;
        }

    }

    public boolean validateAge(int age) {
        if (age >= 19 && age <= 35) {
            return true;
        } else {
            return false;
        }
    }

    public boolean validateName(String name) {
        String nameRegex = "^[a-zA-Z\\s]+$";
        Pattern namePattern = Pattern.compile(nameRegex);
        Matcher nameMatcher = namePattern.matcher(name);
        if (nameMatcher.matches()) {
            return true;
        } else {
            return false;
        }
    }

    public boolean validateCourses(String course) {
        List<String> validCoursesList = List.of("Java", "Python", "DevOps");
        boolean validCourse = false;
        for (String s : validCoursesList) {
            if (course.equalsIgnoreCase(s)) {
                validCourse = true;
            }
        }
        if (validCourse) {
            return true;
        } else {
            System.err.println(course + " is not a valid course.");
            return false;
        }
    }


}
