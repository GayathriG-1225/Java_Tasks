package com.java.PreparedStatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class Question2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/jdbc_Assgn";
		String username = "root";
		String password = "Gayu@kirlosh03";
				
		//Accept student ID and update the mark.
		
		try(Connection con = DriverManager.getConnection(url, username, password);
				Scanner sc = new Scanner(System.in);){
			
			System.out.println("Enter the id :");
			int id = sc.nextInt();
			sc.nextLine();
			
			System.out.println("Enter the new mark :");
			int mark = sc.nextInt();
			sc.nextLine();
			
			String sql = "UPDATE Students SET mark = ?  WHERE id  = ?";
			
			CallableStatement ps  = con.prepareCall(sql);
			
			ps.setInt(1, mark);
			ps.setInt(2,id);
			
			int rows = ps.executeUpdate();
			
			System.out.println(rows + " rows updated");
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}

		
	}

}
