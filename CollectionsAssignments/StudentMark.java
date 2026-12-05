//1.Scenario: You are developing a student management application. You need to store student marks, allow duplicate marks, and retrieve marks using an index.
//Question: Which collection would you use and why?

package com.java.CollectionsAssignments;

import java.util.ArrayList;

public class StudentMark {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> marks = new ArrayList<>();
		
		marks.add(10);
		marks.add(20);
		marks.add(30);
		marks.add(20);
		marks.add(50);
		
		System.out.println("Student Marks : ");
		
		for(int mark : marks) {
			System.out.print(mark + " ");
		}
		marks.add(30);
		System.out.println();
		System.out.println("After adding duplicates :" + marks);
	
		
	}

}
