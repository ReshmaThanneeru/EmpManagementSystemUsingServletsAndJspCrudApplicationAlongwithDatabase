package controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.sql.*;

@WebServlet("/DeleteEmployeeServlet")
public class DeleteEmployeeServlet extends HttpServlet {

    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/empmanagementsystem";
    private static final String JDBC_USER = "root";   // change if needed
    private static final String JDBC_PASS = "root";   // change if needed

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String empId = request.getParameter("empId");
        String message;

        if (empId == null || empId.trim().isEmpty()) {
            message = "Employee ID cannot be empty.";
        } else {
            try (Connection conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS)) {
                conn.setAutoCommit(false); // transaction start

                try {
                    // 1. Delete child rows in login_users
                    String deleteChild = "DELETE FROM login_users WHERE emp_id = ?";
                    try (PreparedStatement stmt1 = conn.prepareStatement(deleteChild)) {
                        stmt1.setString(1, empId);
                        stmt1.executeUpdate();
                    }

                    // 2. Delete from employee
                    String deleteParent = "DELETE FROM employee WHERE emp_id = ?";
                    int rows;
                    try (PreparedStatement stmt2 = conn.prepareStatement(deleteParent)) {
                        stmt2.setString(1, empId);
                        rows = stmt2.executeUpdate();
                    }

                    conn.commit(); // commit both deletions

                    if (rows > 0) {
                        message = "Employee with ID " + empId + " deleted successfully.";
                    } else {
                        message = "No employee found with ID " + empId + ".";
                    }

                } catch (SQLException e) {
                    conn.rollback(); // rollback on error
                    e.printStackTrace();
                    message = "Error deleting employee: " + e.getMessage();
                }
            } catch (SQLException e) {
                e.printStackTrace();
                message = "Database error: " + e.getMessage();
            }
        }

        response.sendRedirect(request.getContextPath() + "/deleteEmployee.jsp?message="
                + URLEncoder.encode(message, "UTF-8"));
    }
}
