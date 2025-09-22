<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login - EmpManagementSystem</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f0f8ff;
            position: relative;
            min-height: 100vh;
            padding-bottom: 60px;
        }
        .login-card {
            padding: 30px;
            border-radius: 15px;
            background-color: rgba(255, 255, 255, 0.95);
            box-shadow: 0 0 15px rgba(0, 0, 0, 0.1);
        }
        .form-error {
            color: red;
            font-size: 0.9rem;
        }
        .carousel img {
            height: 300px;
            object-fit: cover;
        }
        header {
            background-color: #007bff;
            color: white;
            padding: 15px;
            text-align: center;
            font-size: 1.5rem;
            font-weight: bold;
            letter-spacing: 1px;
        }
        .overlay-text {
            background-color: rgba(0, 0, 0, 0.5);
            color: white;
            padding: 15px;
            border-radius: 10px;
        }
        footer {
            background-color: #343a40;
            color: white;
            padding: 10px 0;
            position: absolute;
            bottom: 0;
            width: 100%;
            text-align: center;
        }
        #datetime {
            font-size: 0.9rem;
            color: #ccc;
        }
    </style>
</head>
<body>
<% String error = (String) request.getAttribute("loginError"); %>
<% if (error != null) { %>
<div class="alert alert-danger text-center">
    <%= error %>
</div>
<% } %>

<!-- Header -->
<header>EmpManagementSystem</header>

<!-- Main Layout -->
<div class="container mt-5">
    <div class="row align-items-center">
        <!-- Login Form -->
        <div class="col-md-5">
            <div class="login-card">
                <h4 class="mb-4 text-center">Login</h4>
                <form id="loginForm" action="login-servlet" method="post" onsubmit="return validateLoginForm()">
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
                    <div class="text-center">
                        <button type="submit" class="btn btn-primary px-4">Login</button>
                    </div>
                    <!-- Register Link -->
                    <div class="mt-3 text-center">
                        <span>Don't have an account? <a href="register.jsp">Register here</a></span>
                    </div>
                </form>
            </div>
        </div>

        <!-- Carousel and Description -->
        <div class="col-md-7">
            <!-- Carousel -->
            <div id="empCarousel" class="carousel slide mb-3" data-bs-ride="carousel">
                <div class="carousel-inner rounded shadow-sm">
                    <div class="carousel-item active">
                        <img src="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRyNmpokxfbX601mVu8kiPXDdgI5wpb14Ucyw&s" class="d-block w-100" alt="Office">
                    </div>
                    <div class="carousel-item">
                        <img src="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRyNmpokxfbX601mVu8kiPXDdgI5wpb14Ucyw&s" class="d-block w-100" alt="Team">
                    </div>
                    <div class="carousel-item">
                        <img src="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRyNmpokxfbX601mVu8kiPXDdgI5wpb14Ucyw&s" class="d-block w-100" alt="Tech">
                    </div>
                </div>
                <button class="carousel-control-prev" type="button" data-bs-target="#empCarousel" data-bs-slide="prev">
                    <span class="carousel-control-prev-icon"></span>
                </button>
                <button class="carousel-control-next" type="button" data-bs-target="#empCarousel" data-bs-slide="next">
                    <span class="carousel-control-next-icon"></span>
                </button>
            </div>

            <!-- Paragraphs -->
            <div class="overlay-text">
                <h5>Welcome to EmpManagementSystem</h5>
                <p>
                    Our platform helps streamline employee onboarding, attendance tracking, and HR workflows.
                    Designed for modern organizations, EmpManagementSystem enables efficient personnel management and reporting.
                </p>
                <p>
                    With intuitive dashboards and secure login systems, you can monitor employee data with ease.
                    Start managing your workforce smarter today!
                </p>
            </div>
        </div>
    </div>
</div>

<!-- Footer -->
<footer>
    &copy; 2025 EmpManagementSystem | <span id="datetime"></span>
</footer>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<!-- JS Validation and DateTime -->
<script>
    function validateLoginForm() {
        let email = document.getElementById("email").value.trim();
        let password = document.getElementById("password").value.trim();

        let isValid = true;

        document.getElementById("emailError").innerText = "";
        document.getElementById("passwordError").innerText = "";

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

        return isValid;
    }

    // Date and Time Updater
    function updateDateTime() {
        const now = new Date();
        const formatted = now.toLocaleString();
        document.getElementById("datetime").innerText = formatted;
    }
    setInterval(updateDateTime, 1000);
    updateDateTime();
</script>

</body>
</html>
