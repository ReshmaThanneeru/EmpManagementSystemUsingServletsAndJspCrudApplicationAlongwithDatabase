package controller;

import dbrepository.DbConnectionObject;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register-servlet")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String emailId = request.getParameter("email");
        String password = request.getParameter("password");
        String empId = request.getParameter("empId");

        try (Connection conn = DbConnectionObject.getConnection()) {
            String sql = "INSERT INTO login_users (emp_id, emailId, password) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, empId);
            pstmt.setString(2, emailId);
            pstmt.setString(3, password);

            int rowsInserted = pstmt.executeUpdate();

            PrintWriter out = response.getWriter();
            if (rowsInserted > 0) {
                out.println("<h2>Registration Successful!</h2>");
                response.sendRedirect("login.jsp");
            } else {
                out.println("<h2>Registration Failed!</h2>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            PrintWriter out = response.getWriter();
            out.println("<h2>Error: " + e.getMessage() + "</h2>");
        }
    }
}
