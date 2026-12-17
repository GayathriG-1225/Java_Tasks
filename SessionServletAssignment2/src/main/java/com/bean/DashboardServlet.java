package com.bean;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {

            response.sendRedirect("LoginServlet?expired=true");

            return;
        }

        String username = (String) session.getAttribute("username");

        out.println("<h2>Student Dashboard</h2>");

        out.println("<h3>Welcome " + username + "</h3>");

        out.println("<p>Your session will expire after 2 minutes of inactivity.</p>");

        out.println("<a href='DashboardServlet'>Refresh Dashboard</a><br><br>");

        out.println("<a href='LogoutServlet'>Logout</a>");
    }
}