package com.codegnan.app.UserManagerApp.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteUserServlet extends HttpServlet {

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

        String sql =
                "DELETE FROM users WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, userId);

            int rows = stmt.executeUpdate();

            if (rows > 0) {

                out.println("<h2>User Deleted Successfully!</h2>");

            } else {

                out.println("<h2>User Not Found</h2>");
            }

            out.println(
                    "<br><a href='index.html'>Back to Home</a>");

        } catch (Exception e) {

            out.println("<h2>Delete Failed</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }
}