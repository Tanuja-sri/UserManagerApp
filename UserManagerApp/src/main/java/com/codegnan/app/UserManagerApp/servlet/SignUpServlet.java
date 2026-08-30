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

public class SignUpServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        String checkSql =
                "SELECT username FROM credentials WHERE username = ?";

        String userSql =
                "INSERT INTO users(first_name, last_name) VALUES (?, ?)";

        String credentialSql =
                "INSERT INTO credentials(user_id, username, login_password) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            // Check whether username already exists
            try (PreparedStatement checkStmt =
                         con.prepareStatement(checkSql)) {

                checkStmt.setString(1, username);

                ResultSet rs = checkStmt.executeQuery();

                if (rs.next()) {

                    out.println("<h2>Username already exists!</h2>");
                    out.println("<a href='signup-form.html'>Try Again</a>");
                    return;
                }
            }

            // Insert user
            int userId;

            try (PreparedStatement userStmt =
                         con.prepareStatement(
                                 userSql,
                                 java.sql.Statement.RETURN_GENERATED_KEYS)) {

                userStmt.setString(1, firstName);
                userStmt.setString(2, lastName);

                userStmt.executeUpdate();

                ResultSet keys = userStmt.getGeneratedKeys();

                keys.next();

                userId = keys.getInt(1);
            }

            // Insert credentials
            try (PreparedStatement credentialStmt =
                         con.prepareStatement(credentialSql)) {

                credentialStmt.setInt(1, userId);
                credentialStmt.setString(2, username);
                credentialStmt.setString(3, password);

                credentialStmt.executeUpdate();
            }

            out.println("<html>");
            out.println("<body>");
            out.println("<h2>Registration Successful!</h2>");
            out.println("<p>Welcome, " + firstName + "!</p>");
            out.println("<a href='signin-form.html'>Sign In</a>");
            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {

            out.println("<h2>Registration Failed</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }
}