package com.studentapp;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
@Deprecated
public class Main3 {
    public static void main(String[] args) {

        List<Student> studentList = new ArrayList<>();
        Student s1 = new Student("Arie", 22, "S-23");
        s1.enrollCourse("Java");
        s1.enrollCourse("DevOps");
        // s1.enrollCourse("ref");
        s1.enrollCourse("python");
        //  s1.printStudentInfo();

        Student s2 = new Student("Yusra", 23, "S-24");
        s2.enrollCourse("Java");
        // s2.printStudentInfo();
        Student s3 = new Student("Arinrt", 21, "S-25");
        s3.enrollCourse("DevOps");
        //  s3.printStudentInfo();
        studentList.add(s1);
        studentList.add(s2);
        studentList.add(s3);
        Student s4 = findStudentById("S-23", studentList);
        //System.out.println("Print the S4: ==============" + s4);
       // sortBYStudentName(studentList);
        studentList.sort(Comparator.comparing(Student::getName).thenComparing(Student::getAge));
        for(Student s : studentList) {
            System.out.println("Print =======" + s);
        }
    }

    private static void sortBYStudentName(List<Student> student) {
        Comparator<Student> comparator = (o1, o2) ->o1.getName().compareTo(o2.getName());
    /*    Comparator<Student> comparator = new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return o1.getName().compareTo(o2.getName());
            }
        };

     */
        Collections.sort(student, comparator);
    }

    public static Student findStudentById(String id, List<Student> student) {
        Student result = null;
        try {
            result =
                    student.stream().filter(s -> s.getStudentId().equalsIgnoreCase(id)).findFirst().orElseThrow(() -> new RuntimeException("No data found!!!"));
        } catch (RuntimeException e) {
            System.err.println("Student with Id " + id + " not found.");
        }
        return result;
    }
}