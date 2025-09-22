package controller;

import dbrepository.DbConnectionObject;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/login-servlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String emailId = request.getParameter("email").toLowerCase().trim();
        String password = request.getParameter("password");

        try (Connection conn = DbConnectionObject.getConnection()) {

            // Step 1: Verify login credentials
            String loginSql = "SELECT emp_id FROM login_users WHERE emailId = ? AND password = ?";
            try (PreparedStatement loginStmt = conn.prepareStatement(loginSql)) {
                loginStmt.setString(1, emailId);
                loginStmt.setString(2, password);

                try (ResultSet loginRs = loginStmt.executeQuery()) {
                    if (loginRs.next()) {
                        String empId = loginRs.getString("emp_id");

                        // ✅ No need to check employee/address yet
                        HttpSession session = request.getSession();
                        session.setAttribute("empId", empId);
                        session.setAttribute("email", emailId);

                        response.sendRedirect(request.getContextPath() + "/welcome-servlet");
                        return;
                    }
                }
            }

            // Step 2: Login failed
            request.setAttribute("loginError", "Invalid email or password.");
            request.getRequestDispatcher("login.jsp").forward(request, response);

        } catch (Exception e) {
            log("Login error", e); // log the full stack trace internally
            response.sendError(500, "An unexpected error occurred.");
        }
    }
}
