package com.java.MapAssignment;

import java.util.Map;
import java.util.TreeMap;

public class CollegeRecords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap<Integer, String> students = new TreeMap<>();

        // Adding 5 student records
        students.put(105, "Arun");
        students.put(102, "Priya");
        students.put(104, "Rahul");
        students.put(101, "Divya");
        students.put(103, "Kumar");

        System.out.println("Student Records in Ascending Order:");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }

        // Adding duplicate roll number
        students.put(103, "Vijay");
        System.out.println("\nAfter Updating Roll Number 103:");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }
	}
}
