package com.bean;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	PrintWriter out = response.getWriter();

        response.setContentType("text/html");

        String id = request.getParameter("empid");
        String Employee_name = request.getParameter("emp_name");
        String Email = request.getParameter("email");
        String Department = request.getParameter("dept");
        String Salary = request.getParameter("salary");

        String url = "jdbc:mysql://localhost:3306/GCE";
        String username = "root";
        String password = "Gayu@kirlosh03";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            String sql = "INSERT INTO students (id, name, email, department, salary) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(id));
            ps.setString(2, Employee_name);
            ps.setString(3, Email);
            ps.setString(4, Department);
            ps.setDouble(5, Double.parseDouble(Salary));

            int result = ps.executeUpdate();

            if (result > 0) {
                out.println("<h2>Employee Registered Successfully!</h2>");
            } else {
                out.println("<h2>Registration Failed!</h2>");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);
    }
}