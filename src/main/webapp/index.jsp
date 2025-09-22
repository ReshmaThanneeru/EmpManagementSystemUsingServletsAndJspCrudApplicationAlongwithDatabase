<%@ page isELIgnored="false" %>
<%-- You can also add this if JSTL is needed later: --%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Employee Registration Form</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #eaf7ff; /* Light blue */
        }

        .form-card {
            background-color: white;
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0 0 15px rgba(0, 0, 0, 0.1);
        }

        legend {
            font-size: 1.1rem;
            font-weight: bold;
        }
    </style>
</head>
<body>
<c:if test="${not empty empExists}">
    <div class="alert ${empExists ? 'alert-danger' : 'alert-success'}" role="alert">
        <c:choose>
            <c:when test="${empExists}">
                Employee ID '${empId}' already exists in the database!
            </c:when>
            <c:otherwise>
                Employee ID '${empId}' registered successfully.
            </c:otherwise>
        </c:choose>
    </div>
</c:if>

<div class="container mt-5">
    <div class="form-card">
        <h2 class="text-center mb-4">Employee Registration</h2>
        <form action="emp-insert" method="post">
            <div class="row">

                <!-- Employee Form -->
                <div class="col-md-6">
                    <fieldset class="border p-3 rounded mb-4">
                        <legend class="w-auto px-2">Employee Info</legend>

                        <div class="mb-3">
                            <label for="empId" class="form-label">Employee ID</label>
                            <input type="text" class="form-control" id="empId" name="empId" required>
                        </div>

                        <div class="mb-3">
                            <label for="empName" class="form-label">Employee Name</label>
                            <input type="text" class="form-control" id="empName" name="empName" required>
                        </div>

                        <div class="mb-3">
                            <label for="empOrganisation" class="form-label">Organisation</label>
                            <input type="text" class="form-control" id="empOrganisation" name="empOrganisation" required>
                        </div>

                        <div class="mb-3">
                            <label for="empSalary" class="form-label">Salary</label>
                            <input type="number" class="form-control" id="empSalary" name="empSalary" required>
                        </div>

                        <div class="mb-3">
                            <label for="empGender" class="form-label">Gender</label>
                            <select class="form-select" id="empGender" name="empGender" required>
                                <option selected disabled value="">Choose...</option>
                                <option value="M">Male</option>
                                <option value="F">Female</option>
                                <option value="O">Other</option>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label for="empBirthDate" class="form-label">Birth Date</label>
                            <input type="date" class="form-control" id="empBirthDate" name="empBirthDate" required>
                        </div>

                        <div class="mb-3">
                            <label for="empJoiningDate" class="form-label">Joining Date</label>
                            <input type="date" class="form-control" id="empJoiningDate" name="empJoiningDate" required>
                        </div>
                    </fieldset>
                </div>

                <!-- Address Form -->
                <div class="col-md-6">
                    <fieldset class="border p-3 rounded mb-4">
                        <legend class="w-auto px-2">Address Info</legend>

                        <div class="mb-3">
                            <label for="streetName" class="form-label">Street Name</label>
                            <input type="text" class="form-control" id="streetName" name="streetName" required>
                        </div>

                        <div class="mb-3">
                            <label for="doorNumber" class="form-label">Door Number</label>
                            <input type="text" class="form-control" id="doorNumber" name="doorNumber" required>
                        </div>

                        <div class="mb-3">
                            <label for="city" class="form-label">City</label>
                            <input type="text" class="form-control" id="city" name="city" required>
                        </div>

                        <div class="mb-3">
                            <label for="state" class="form-label">State</label>
                            <input type="text" class="form-control" id="state" name="state" required>
                        </div>

                        <div class="mb-3">
                            <label for="pincode" class="form-label">Pincode</label>
                            <input type="text" class="form-control" id="pincode" name="pincode" required>
                        </div>

                        <div class="mb-3">
                            <label for="country" class="form-label">Country</label>
                            <select class="form-select" id="country" name="country" required>
                                <option selected disabled value="">Choose Country...</option>
                                <option value="India">India</option>
                                <option value="United States">United States</option>
                                <option value="United Kingdom">United Kingdom</option>
                                <option value="Canada">Canada</option>
                                <option value="Australia">Australia</option>
                                <option value="Germany">Germany</option>
                                <option value="France">France</option>
                                <option value="Japan">Japan</option>
                                <option value="China">China</option>
                                <option value="Brazil">Brazil</option>
                            </select>
                        </div>
                    </fieldset>
                </div>
            </div>

            <!-- Submit Button -->
            <div class="text-center">
                <button type="submit" class="btn btn-primary px-4">Register Employee</button>
            </div>
        </form>
    </div>
</div>

</body>
</html>
