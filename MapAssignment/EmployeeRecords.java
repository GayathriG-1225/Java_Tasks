package com.java.MapAssignment;

import java.util.HashMap;

public class EmployeeRecords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer, String> employees = new HashMap<>();

        // Adding 5 employee records
        employees.put(101, "Arun");
        employees.put(102, "Priya");
        employees.put(103, "Rahul");
        employees.put(104, "Divya");
        employees.put(105, "Kumar");

        System.out.println("Employee Records:");
        System.out.println(employees);

        // Inserting duplicate key
        employees.put(103, "Vijay");

        System.out.println("\nAfter Updating Employee ID 103:");

        System.out.println(employees);
	}

}
