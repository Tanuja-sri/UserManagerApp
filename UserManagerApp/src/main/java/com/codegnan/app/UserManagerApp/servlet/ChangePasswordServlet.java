package com.codegnan.app.UserManagerApp.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ChangePasswordServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        int userId =
                Integer.parseInt(
                        request.getParameter("userId"));

        String username =
                request.getParameter("username");

        String newPassword =
                request.getParameter("newPassword");

        String sql =
                "UPDATE credentials " +
                "SET login_password = ? " +
                "WHERE user_id = ? AND username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, newPassword);
            stmt.setInt(2, userId);
            stmt.setString(3, username);

            int rows = stmt.executeUpdate();

            if (rows > 0) {

                out.println(
                        "<h2>Password Updated Successfully!</h2>");

            } else {

                out.println(
                        "<h2>Failed to Update Password</h2>");

                out.println(
                        "<p>Check User ID and Username.</p>");
            }

            out.println(
                    "<br><a href='index.html'>Back to Home</a>");

        } catch (Exception e) {

            out.println("<h2>Error</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }
}