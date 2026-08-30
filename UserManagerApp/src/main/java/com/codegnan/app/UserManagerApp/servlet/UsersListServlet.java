package com.codegnan.app.UserManagerApp.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsersListServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String sql =
                "SELECT u.user_id, u.first_name, u.last_name, " +
                "c.username " +
                "FROM users u " +
                "JOIN credentials c ON u.user_id = c.user_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            out.println("<html>");
            out.println("<head>");
            out.println("<title>Users List</title>");
            out.println("</head>");

            out.println("<body>");

            out.println("<h2>All Users</h2>");

            out.println("<table border='1' cellpadding='10'>");

            out.println("<tr>");
            out.println("<th>User ID</th>");
            out.println("<th>First Name</th>");
            out.println("<th>Last Name</th>");
            out.println("<th>Username</th>");
            out.println("</tr>");

            while (rs.next()) {

                out.println("<tr>");

                out.println("<td>"
                        + rs.getInt("user_id")
                        + "</td>");

                out.println("<td>"
                        + rs.getString("first_name")
                        + "</td>");

                out.println("<td>"
                        + rs.getString("last_name")
                        + "</td>");

                out.println("<td>"
                        + rs.getString("username")
                        + "</td>");

                out.println("</tr>");
            }

            out.println("</table>");

            out.println("<br>");
            out.println("<a href='index.html'>Back to Home</a>");

            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {

            out.println("<h2>Error loading users</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }
}