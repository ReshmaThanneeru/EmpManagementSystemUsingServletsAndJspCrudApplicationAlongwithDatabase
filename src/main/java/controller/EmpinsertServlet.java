package controller;


import model.Address;
import model.Employee;
import repositoryImpl.EmpManagementRepImpl;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;

// Map this servlet to /emp-insert (same as the form action)
@WebServlet(name="empInsert",value = "/emp-insert")
public class EmpinsertServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get form data from request
        String empId = request.getParameter("empId");
        String empName = request.getParameter("empName");
        String empOrganisation = request.getParameter("empOrganisation");
        String empSalary = request.getParameter("empSalary");
        String empGender = request.getParameter("empGender");
        String empBirthDate = request.getParameter("empBirthDate");
        String empJoiningDate = request.getParameter("empJoiningDate");
        String doorNumber = request.getParameter("doorNumber");
        String streetName = request.getParameter("streetName");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String pincode = request.getParameter("pincode");
        String country = request.getParameter("country");

        // Construct the Address and Employee objects using the received data
        Address address = new Address(
                streetName,
                city,
                state,
                pincode,
                country,
                doorNumber
        );

        Employee employee = new Employee(
                empId,
                empName,
                empOrganisation,
                Double.parseDouble(empSalary),
                empGender.charAt(0),
                Date.valueOf(empBirthDate),
                Date.valueOf(empJoiningDate),
                address
        );

        try {
            EmpManagementRepImpl empRepo = new EmpManagementRepImpl();

            // Validate if the empId already exists in both tables
            boolean checkData = empRepo.checkEmpIdExistsOrNot(employee);

            if (checkData) {
                // Employee already exists — set error message and forward back to form
                request.setAttribute("empExists", true);
                request.setAttribute("empId", empId);
                RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
                dispatcher.forward(request, response);
            } else {
                // Proceed with insert
                empRepo.insertEmpDetails(employee);
                request.setAttribute("empExists", false);
                request.setAttribute("empId", empId);
                RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
                dispatcher.forward(request, response);
                response.sendRedirect("welcome-servlet");
            }

        } catch (Exception e) {
            throw new ServletException("Error inserting employee", e);
        }

      /*  // Generate confirmation page
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("    <meta charset='UTF-8'>");
        out.println("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("    <title>Employee Registration Confirmation</title>");
        out.println("    <link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container mt-5'>");

        out.println("<div class='alert alert-success text-center' role='alert'>");
        out.println("  <h2 class='alert-heading'>Employee Registered Successfully!</h2>");
        out.println("  <hr>");
        out.println("  <p class='mb-0'>Thank you for registering the new employee.</p>");
        out.println("</div>");

        out.println("<div class='card shadow-sm mt-4'>");
        out.println("  <div class='card-header bg-primary text-white'>");
        out.println("    <h4 class='mb-0'>Employee Details</h4>");
        out.println("  </div>");
        out.println("  <div class='card-body'>");
        out.println("    <p><strong>ID:</strong> " + empId + "</p>");
        out.println("    <p><strong>Name:</strong> " + empName + "</p>");
        out.println("    <p><strong>Organisation:</strong> " + empOrganisation + "</p>");
        out.println("    <p><strong>Salary:</strong> " + empSalary + "</p>");
        out.println("    <p><strong>Gender:</strong> " + empGender + "</p>");
        out.println("    <p><strong>Birth Date:</strong> " + empBirthDate + "</p>");
        out.println("    <p><strong>Joining Date:</strong> " + empJoiningDate + "</p>");
        out.println("  </div>");
        out.println("</div>");

        out.println("<div class='card shadow-sm mt-4'>");
        out.println("  <div class='card-header bg-info text-white'>");
        out.println("    <h4 class='mb-0'>Address Details</h4>");
        out.println("  </div>");
        out.println("  <div class='card-body'>");
        out.println("    <p class='mb-0'>" + empId + " " + doorNumber + ", " + streetName + ", " + city + ", " + state + ", " + pincode + ", " + country + "</p>");
        out.println("  </div>");
        out.println("</div>");

        out.println("</div>");
        out.println("<script src='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js'></script>");
        out.println("</body>");
        out.println("</html>");*/
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }
}