//3. Scenario: Multiple threads are accessing and modifying a student record collection. You need synchronized collection methods.
//Question: Which collection would you choose?


package com.java.CollectionsAssignments;

import java.util.Vector;

public class StudentRecord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector<String> students = new Vector<>();

        // Adding 5 records
        students.add("Arun");
        students.add("Priya");
        students.add("Rahul");
        students.add("Divya");
        students.add("Kumar");

        System.out.println("Student Records: " + students);

        // Creating Thread 1
        Thread t1 = new Thread(() -> {

            students.add("Vijay");

            System.out.println("Thread 1: Record added");

        });

        // Creating Thread 2
        Thread t2 = new Thread(() -> {

            students.add("Kavya");

            System.out.println("Thread 2: Record added");

        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final Records: " + students);
	}

}
