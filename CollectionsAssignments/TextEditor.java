//5. Scenario: You are developing a text editor. You need to maintain recent operations and retrieve the latest operation first.
//Question: Which collection would you use?

package com.java.CollectionsAssignments;

import java.util.Stack;

public class TextEditor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<String> operations = new Stack<>();

        // Adding 5 operations
        operations.push("Type Hello");
        operations.push("Type Java");
        operations.push("Copy Text");
        operations.push("Paste Text");
        operations.push("Delete Text");

        System.out.println("Operations: " + operations);

        // Retrieve latest operation
        System.out.println("Latest Operation: " + operations.peek());

        // Undo latest operation
        System.out.println("Undo: " + operations.pop());

        // Display remaining operations
        System.out.println("Remaining Operations: " + operations);
	}

}
