package controller;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.sql.*;

@WebServlet("/UpdateEmployeeServlet")
public class UpdateEmployeeServlet extends HttpServlet {

    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/empmanagementsystem";
    private static final String JDBC_USER = "root";  // change if needed
    private static final String JDBC_PASS = "root";  // change if needed

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String empId = request.getParameter("empId");
        String empName = request.getParameter("empName");
        String empDept = request.getParameter("empDept");
        String empSalary = request.getParameter("empSalary");

        String message;

        if (empId == null || empId.trim().isEmpty()) {
            message = "Employee ID cannot be empty.";
        } else {
            try (Connection conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS)) {
                String sql = "UPDATE employee SET emp_name = ?, emp_organisation = ?, emp_salary = ? WHERE emp_id = ?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, empName);
                    stmt.setString(2, empDept);
                    stmt.setString(3, empSalary);
                    stmt.setString(4, empId);

                    int rows = stmt.executeUpdate();
                    if (rows > 0) {
                        message = "Employee with ID " + empId + " updated successfully.";
                    } else {
                        message = "No employee found with ID " + empId + ".";
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
                message = "Error updating employee: " + e.getMessage();
            }
        }

        response.sendRedirect(request.getContextPath() + "/updateEmployee.jsp?message="
                + URLEncoder.encode(message, "UTF-8"));
    }
}

