package com.java.MapAssignment;

import java.util.LinkedHashMap;
import java.util.Map;

public class CustomerOrders {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedHashMap<Integer, String> orders = new LinkedHashMap<>();

        // Adding 5 orders
        orders.put(501, "Laptop");
        orders.put(502, "Mobile");
        orders.put(503, "Headphones");
        orders.put(504, "Keyboard");
        orders.put(505, "Mouse");

        System.out.println("Customer Orders:");

        for (Map.Entry<Integer, String> entry : orders.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }

        // Adding duplicate order ID
        orders.put(503, "Smart Watch");

        System.out.println("\nAfter Updating Order 503:");

        for (Map.Entry<Integer, String> entry : orders.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }

	}

}
