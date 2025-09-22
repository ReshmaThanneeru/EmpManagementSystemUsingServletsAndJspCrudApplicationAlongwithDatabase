<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Add Employee - EmpManagementSystem</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f0f8ff;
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
        header {
            background-color: #007bff;
            color: white;
            padding: 15px;
            text-align: center;
            font-size: 1.75rem;
            font-weight: bold;
        }
        .datetime {
            font-size: 0.95rem;
            color: #333;
        }
    </style>
</head>
<body>

<!-- Date and Time -->
<div class="container-fluid mt-2">
    <div class="d-flex justify-content-end">
        <span id="datetime" class="datetime me-4"></span>
    </div>
</div>

<!-- Header -->
<header>EmpManagementSystem - Add Employee</header>

<!-- Add Employee Form Section -->
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="form-card">
                <h4 class="mb-4 text-center">Registration Form</h4>
                <form id="registerForm" action="welcome-servlet" method="post" onsubmit="return validateRegisterForm()">
                    <div class="mb-3">
                        <label for="email" class="form-label">Email address</label>
                        <input type="text" class="form-control" id="email" name="email" placeholder="Enter email">
                        <div id="emailError" class="form-error"></div>
                    </div>
                    <div class="mb-3">
                        <label for="password" class="form-label">Password</label>
                        <input type="password" class="form-control" id="password" name="password" placeholder="Enter password">
                        <div id="passwordError" class="form-error"></div>
                    </div>
                    <div class="mb-3">
                        <label for="empId" class="form-label">Employee ID</label>
                        <input type="text" class="form-control" id="empId" name="empId" placeholder="Enter Employee ID">
                        <div id="empIdError" class="form-error"></div>
                    </div>
                    <div class="text-center">
                        <button type="submit" class="btn btn-success px-4">Register</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<!-- JavaScript -->
<script>
    // Update current date and time
    function updateDateTime() {
        const now = new Date();
        document.getElementById("datetime").innerText = now.toLocaleString();
    }

    // Start date time update loop
    setInterval(updateDateTime, 1000);
    updateDateTime();

    // Form validation
    function validateRegisterForm() {
        let email = document.getElementById("email").value.trim();
        let password = document.getElementById("password").value.trim();
        let empId = document.getElementById("empId").value.trim();
        let isValid = true;

        document.getElementById("emailError").innerText = "";
        document.getElementById("passwordError").innerText = "";
        document.getElementById("empIdError").innerText = "";

        if (email === "") {
            document.getElementById("emailError").innerText = "Email is required";
            isValid = false;
        } else if (!/^\S+@\S+\.\S+$/.test(email)) {
            document.getElementById("emailError").innerText = "Enter a valid email address";
            isValid = false;
        }

        if (password === "") {
            document.getElementById("passwordError").innerText = "Password is required";
            isValid = false;
        } else if (password.length < 6) {
            document.getElementById("passwordError").innerText = "Password must be at least 6 characters";
            isValid = false;
        }

        if (empId === "") {
            document.getElementById("empIdError").innerText = "Employee ID is required";
            isValid = false;
        }

        return isValid;
    }
</script>

</body>
</html>
