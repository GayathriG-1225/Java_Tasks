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
import java.sql.ResultSet;

/**
 * Servlet implementation class SearchServlet
 */
@WebServlet("/SearchServlet")
public class SearchServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SearchServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.sendRedirect("Search.html");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		
		String id = request.getParameter("emp_id");
		

        String url = "jdbc:mysql://localhost:3306/GCE";
        String username = "root";
        String password = "Gayu@kirlosh03";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            String sql = "select * from students where id = (?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(id));
            
            ResultSet res = ps.executeQuery();
            

            if (res.next()) {

                out.println("<h2>Student Details</h2>");
                
                out.println("<table cellpading='1' border='1'>");
                out.println("<tr>");
                
                out.println("<th>StudentId</th>");
                out.println("<th>StudentName</th>");
                out.println("<th>Email</th>");
                out.println("<th>Salary</th>");
                
                out.println("<tr>");
                out.println("<td>"+res.getInt("id")+"</td>");
                out.println("<td> "+ res.getString("name") + "</td>");
                out.println("<td>"+ res.getString("email") + "</td>");
                out.println("<td>" + res.getString("salary") +"</td>");
                out.println("</table>");

                
                
               

            } else {

                out.println("<h2>Student Not Found!</h2>");
            
		}
        }
        catch(Exception e) {
        	e.printStackTrace();
        }

	}
}