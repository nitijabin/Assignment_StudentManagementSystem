package com.studentapp;

import java.util.ArrayList;
import java.util.List;

public class Student extends ValidateStudentData {
    private String name;
    private int age;
    private String studentId;
    private List<String> courses;

    public Student(String name, int age, String studentId) {
        this.name = name;
        this.age = age;
        this.studentId = studentId;
        courses = new ArrayList<>();

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", studentId='" + studentId + '\'' +
                ", courses=" + courses +
                '}';
    }

    public void printStudentInfo() {
        System.out.println("===== Student Information =====");
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
        System.out.println("Student Id: " + studentId);
        System.out.println("Student Course: " + courses);
    }

    public void enrollCourse(String course) {
        if (validateCourses(course)) {
            if (courses.contains(course.toUpperCase())) {
                System.err.println("This course is already added for the student. ");
            } else {
                courses.add(course.toUpperCase());
                System.out.println(name + " is enrolled to " + course + " successfully!!!");
            }
        }
    }
}

