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

public class SignInServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        String sql =
                "SELECT u.first_name, u.last_name " +
                "FROM users u " +
                "JOIN credentials c ON u.user_id = c.user_id " +
                "WHERE c.username = ? AND c.login_password = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");

                out.println("<html>");
                out.println("<body>");

                out.println("<h2>Welcome!</h2>");

                out.println("<p>Hello "
                        + firstName + " "
                        + lastName + "</p>");

                out.println("<p>Login successful.</p>");

                out.println("<a href='index.html'>Home</a>");

                out.println("</body>");
                out.println("</html>");

            } else {

                out.println("<h2>Login Failed</h2>");
                out.println("<p>Invalid username or password.</p>");

                out.println(
                        "<a href='signin-form.html'>Try Again</a>");
            }

        } catch (Exception e) {

            out.println("<h2>Database Error</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }
}