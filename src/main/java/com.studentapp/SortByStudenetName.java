package com.studentapp;

import java.util.Collections;
import java.util.Comparator;

public class SortByStudenetName {

    public static void sortBYStudentName() {
        Comparator<Student> comparator = (o1, o2) ->o1.getName().compareTo(o2.getName());
        Collections.sort(Main.studentList, comparator);
        System.out.println("Student list is sorted.");
        PrintAllStudentData.printAllStudentData();
    }


}
