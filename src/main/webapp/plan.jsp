<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
     <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>workout plan</title>
</head>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container">

<div class="row justify-content-center mt-5">

<div class="col-md-6">

<div class="card shadow p-4">

<h2 class="text-center mb-4">🏋 Fitness Plan Generator</h2>

<form action="suggestPlan" method="post">

<div class="mb-3">

<label class="form-label">Age</label>

<input type="number"
name="age"
class="form-control"
placeholder="Enter your age"
required>

</div>

<div class="mb-3">

<label class="form-label">Weight (kg)</label>

<input type="number"
name="weight"
class="form-control"
placeholder="Enter your weight"
required>

</div>

<div class="mb-3">

<label class="form-label">Goal</label>

<select name="goal" class="form-select">

<option value="Weight Loss">Weight Loss</option>
<option value="Weight Gain">Weight Gain</option>
<option value="Fitness">Fitness</option>

</select>

</div>

<button class="btn btn-success w-100">
Generate Plan
</button>

</form>

<hr>

<div class="text-center">

<h4 class="text-primary">${plan}</h4>

</div>
<div class="text-center mt-3">
<a href="/dashboard" class="btn btn-primary w-100">Home</a>
</div>
</div>

</div>

</div>

</div>

</body>
</html>