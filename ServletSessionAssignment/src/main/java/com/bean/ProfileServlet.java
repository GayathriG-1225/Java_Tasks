package com.bean;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("id") == null) {
            response.sendRedirect("index.html");
            return;
        }

        String id = (String) session.getAttribute("id");
        String name = (String) session.getAttribute("name");
        String course = (String) session.getAttribute("course");

        out.println("<h2>Student Profile</h2>");

        out.println("Student ID: " + id + "<br><br>");
        out.println("Student Name: " + name + "<br><br>");
        out.println("Course: " + course + "<br><br>");

        out.println("<a href='CourseServlet'>View Course</a><br><br>");

        out.println("<a href='LogoutServlet'>Logout</a>");
    }
}