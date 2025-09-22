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
    <title>Update Employee - EmpManagementSystem</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .form-card {
            background-color: #fff;
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0 0 10px rgba(0,0,0,0.15);
        }
        header {
            background-color: #0d6efd;
            color: white;
            padding: 15px;
            text-align: center;
            font-size: 1.75rem;
            font-weight: bold;
        }
    </style>
</head>
<body>

<header>EmpManagementSystem - Update Employee</header>

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="form-card">
                <h4 class="mb-4 text-center">Update Employee</h4>
                <form action="UpdateEmployeeServlet" method="post">
                    <div class="mb-3">
                        <label for="empId" class="form-label">Employee ID</label>
                        <input type="text" class="form-control" id="empId" name="empId" placeholder="Enter Employee ID" required>
                    </div>
                    <div class="mb-3">
                        <label for="empName" class="form-label">Employee Name</label>
                        <input type="text" class="form-control" id="empName" name="empName" placeholder="Enter New Employee Name" required>
                    </div>
                    <div class="mb-3">
                        <label for="empDept" class="form-label">Department</label>
                        <input type="text" class="form-control" id="empDept" name="empDept" placeholder="Enter New Department">
                    </div>
                    <div class="mb-3">
                        <label for="empSalary" class="form-label">Salary</label>
                        <input type="number" class="form-control" id="empSalary" name="empSalary" placeholder="Enter New Salary">
                    </div>
                    <div class="text-center">
                        <button type="submit" class="btn btn-primary px-4">Update</button>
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

