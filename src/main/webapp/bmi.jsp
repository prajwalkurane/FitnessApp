<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>BMI Calculator</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container">

<div class="row justify-content-center mt-5">

<div class="col-md-5">

<div class="card shadow p-4">

<h2 class="text-center mb-4">⚖ BMI Calculator</h2>

<form action="calculateBMI" method="post">

<label class="form-label">Height (cm)</label>

<input type="number"
name="height"
class="form-control"
placeholder="Enter height"
required>

<br>

<label class="form-label">Weight (kg)</label>

<input type="number"
name="weight"
class="form-control"
placeholder="Enter weight"
required>

<br>

<button class="btn btn-primary w-100">
Calculate BMI
</button>

</form>

<hr>

<div class="text-center">

<h4>Your BMI :
<span class="text-success">${bmi}</span>
</h4>

<h5>Category :
<span class="text-danger">${category}</span>
</h5>
<div class="text-center mt-3">
<a href="/dashboard" class="btn btn-primary w-100">Home</a>
</div>
</div>

</div>

</div>

</div>

</div>

</body>
</html>