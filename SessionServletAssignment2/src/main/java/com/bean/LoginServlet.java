package com.bean;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String expired = request.getParameter("expired");

        if ("true".equals(expired)) {
            response.getWriter().println(
                "<h3>Your session has expired! Please login again.</h3>");
        }

        response.getWriter().println("<h2>Institute Login</h2>");

        response.getWriter().println("<form action='LoginServlet' method='post'>");

        response.getWriter().println("Username: <input type='text' name='username' required><br><br>");

        response.getWriter().println("Password: <input type='password' name='password' required><br><br>");

        response.getWriter().println("<input type='submit' value='Login'>");

        response.getWriter().println("</form>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username.equals("Gayathri") && password.equals("1234")) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            session.setMaxInactiveInterval(120);

            response.sendRedirect("DashboardServlet");

        } else {

            response.getWriter().println("<h3>Invalid Username or Password</h3>");

            response.getWriter().println("<a href='LoginServlet'>Try Again</a>");
        }
    }
}