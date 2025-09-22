package controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.sql.*;

@WebServlet("/FindEmployeeServlet")
public class FindEmployeeServlet extends HttpServlet {

    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/empmanagementsystem";
    private static final String JDBC_USER = "root";   // change if needed
    private static final String JDBC_PASS = "root";   // change if needed

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String empId = request.getParameter("empId");
        String message = null, empName = null, empOrg = null, empSalary = null,
                empGender = null, empBirth = null, empJoin = null;

        if (empId == null || empId.trim().isEmpty()) {
            message = "Employee ID cannot be empty.";
        } else {
            try (Connection conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS)) {
                String sql = "SELECT emp_name, emp_organisation, emp_salary, emp_gender, emp_birth_date, emp_joining_date " +
                        "FROM employee WHERE emp_id = ?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, empId);
                    try (ResultSet rs = stmt.executeQuery()) {
                        if (rs.next()) {
                            empName = rs.getString("emp_name");
                            empOrg = rs.getString("emp_organisation");
                            empSalary = String.valueOf(rs.getDouble("emp_salary"));
                            empGender = rs.getString("emp_gender");
                            empBirth = rs.getString("emp_birth_date");
                            empJoin = rs.getString("emp_joining_date");
                        } else {
                            message = "No employee found with ID " + empId + ".";
                        }
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
                message = "Error finding employee: " + e.getMessage();
            }
        }

        // Build redirect URL
        String redirectUrl = request.getContextPath() + "/findEmployee.jsp?";
        if (message != null) {
            redirectUrl += "message=" + URLEncoder.encode(message, "UTF-8");
        } else {
            redirectUrl += "empName=" + URLEncoder.encode(empName, "UTF-8")
                    + "&empOrg=" + URLEncoder.encode(empOrg, "UTF-8")
                    + "&empSalary=" + URLEncoder.encode(empSalary, "UTF-8")
                    + "&empGender=" + URLEncoder.encode(empGender, "UTF-8")
                    + "&empBirth=" + URLEncoder.encode(empBirth, "UTF-8")
                    + "&empJoin=" + URLEncoder.encode(empJoin, "UTF-8");
        }

        response.sendRedirect(redirectUrl);
    }
}
