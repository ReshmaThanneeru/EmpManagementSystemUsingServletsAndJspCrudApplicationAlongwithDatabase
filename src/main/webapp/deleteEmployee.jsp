<%--
  Created by IntelliJ IDEA.
  User: SREENIVASULU
  Date: 20-07-2025
  Time: 20:00
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Delete Employee - EmpManagementSystem</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .form-card {
            background-color: #fff;
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0 0 10px rgba(0,0,0,0.15);
        }
        header {
            background-color: #dc3545;
            color: white;
            padding: 15px;
            text-align: center;
            font-size: 1.75rem;
            font-weight: bold;
        }
    </style>
</head>
<body>

<header>EmpManagementSystem - Delete Employee</header>

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="form-card">
                <h4 class="mb-4 text-center">Delete Employee</h4>
                <form action="DeleteEmployeeServlet" method="post">
                    <div class="mb-3">
                        <label for="empId" class="form-label">Employee ID</label>
                        <input type="text" class="form-control" id="empId" name="empId" placeholder="Enter Employee ID">
                    </div>
                    <div class="text-center">
                        <button type="submit" class="btn btn-danger px-4">Delete</button>
                    </div>
                </form>
                <%
                    String message = request.getParameter("message");
                    if (message != null) {
                %>
                <div class="alert alert-info mt-3"><%= message %></div>
                <% } %>
            </div>
        </div>
    </div>
</div>

</body>
</html>
