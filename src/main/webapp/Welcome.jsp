<%--
  Created by IntelliJ IDEA.
  User: SREENIVASULU
  Date: 20-07-2025
  Time: 20:00
  To change this template use File | Settings | File Templates.
--%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Welcome - EmpManagementSystem</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f5f9ff;
        }
        .sidebar {
            background-color: #e3f2fd;
            height: 100vh;
            padding-top: 20px;
        }
        .sidebar a {
            display: block;
            padding: 10px 20px;
            font-weight: 500;
            color: #000;
            text-decoration: none;
        }
        .sidebar a:hover {
            background-color: #bbdefb;
            border-radius: 5px;
        }
        .header-title {
            font-size: 1.8rem;
            font-weight: bold;
        }
        .logout-btn {
            margin-left: auto;
        }
        .form-card {
            background-color: #fff;
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0 0 10px rgba(0,0,0,0.15);
        }
        .form-error {
            color: red;
            font-size: 0.9rem;
        }
    </style>
</head>
<body>
<%
    // Server-side date/time
    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
    String currentDateTime = sdf.format(new Date());
    String pageOne = request.getParameter("page");
%>

<!-- Header -->
<nav class="navbar navbar-expand-lg px-4 position-relative bg-success">
    <div class="position-absolute top-50 start-50 translate-middle">
        <span class="header-title text-white">EmpManagementSystem</span>
    </div>
    <div class="logout-btn ms-auto">
        <a href="logout-servlet" class="btn btn-light">Logout</a>
    </div>
</nav>

<!-- Layout -->
<div class="container-fluid">
    <div class="row">
        <!-- Sidebar -->
        <div class="col-md-2 sidebar">
            <a href="Welcome.jsp?page=index">Add Employee</a>
            <a href="Welcome.jsp?page=deleteEmployee">Delete Employee</a>
            <a href="Welcome.jsp?page=findEmployee">Find Employee</a>
            <a href="Welcome.jsp?page=updateEmployee">Update Employee</a>
        </div>

        <!-- Dynamic Content Area -->
        <div class="col-md-9 p-4" style="min-height: 500px;">
            <%
                if ("index".equals(pageOne)) {
            %>
            <jsp:include page="index.jsp" />
            <%
            } else if("deleteEmployee".equals(pageOne)){%>
            <jsp:include page="deleteEmployee.jsp" />
            <%
            }

            else if("findEmployee".equals(pageOne)){%>
            <jsp:include page="findEmployee.jsp" />
            <%
            }

            else if("updateEmployee".equals(pageOne)){%>
            <jsp:include page="updateEmployee.jsp" />
            <%
            }


            else {


            %>
            <div class="text-center d-flex flex-column justify-content-center align-items-center" style="min-height: 100%;">
                <h3>Welcome to the Employee Management System</h3><%=session.getAttribute("empId")%>
                <p>Select an option from the left to begin.</p>
                <p class="text-muted">Current Date & Time: <strong><%= currentDateTime %></strong></p>
            </div>
            <%
                }
            %>
        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
