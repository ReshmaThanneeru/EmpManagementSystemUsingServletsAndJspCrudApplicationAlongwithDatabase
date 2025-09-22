<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Find Employee - EmpManagementSystem</title>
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
            background-color: #198754;
            color: white;
            padding: 15px;
            text-align: center;
            font-size: 1.75rem;
            font-weight: bold;
        }
    </style>
</head>
<body>

<header>EmpManagementSystem - Find Employee</header>

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="form-card">
                <h4 class="mb-4 text-center">Search Employee</h4>
                <form action="${pageContext.request.contextPath}/FindEmployeeServlet" method="post">
                    <div class="mb-3">
                        <label for="empId" class="form-label">Employee ID</label>
                        <input type="text" class="form-control" id="empId" name="empId" placeholder="Enter Employee ID" required>
                    </div>
                    <div class="text-center">
                        <button type="submit" class="btn btn-success px-4">Find</button>
                    </div>
                </form>

                <%
                    String message = request.getParameter("message");
                    String empName = request.getParameter("empName");
                    String empOrg = request.getParameter("empOrg");
                    String empSalary = request.getParameter("empSalary");
                    String empGender = request.getParameter("empGender");
                    String empBirth = request.getParameter("empBirth");
                    String empJoin = request.getParameter("empJoin");

                    if (message != null) {
                %>
                <div class="alert alert-info mt-3"><%= message %></div>
                <% } else if (empName != null) { %>
                <div class="alert alert-success mt-3">
                    <strong>Employee Details:</strong><br>
                    Name: <%= empName %><br>
                    Organisation: <%= empOrg %><br>
                    Salary: <%= empSalary %><br>
                    Gender: <%= empGender %><br>
                    Birth Date: <%= empBirth %><br>
                    Joining Date: <%= empJoin %>
                </div>
                <% } %>
            </div>
        </div>
    </div>
</div>

</body>
</html>
