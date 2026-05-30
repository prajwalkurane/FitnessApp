<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Diet plan</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container mt-5">

<h2 class="text-center mb-4">🥗 Diet Plan</h2>

<div class="card shadow p-4">

<form action="saveDiet" method="post">

<div class="mb-3">
<label class="form-label">Meal Name</label>
<input type="text" name="mealName" class="form-control" placeholder="Enter meal name">
</div>

<div class="mb-3">
<label class="form-label">Calories</label>
<input type="number" name="calories" class="form-control" placeholder="Enter calories">
</div>

<div class="mb-3">
<label class="form-label">Meal Type</label>

<select name="mealType" class="form-select">

<option>Breakfast</option>
<option>Lunch</option>
<option>Dinner</option>
<option>Snack</option>

</select>

</div>

<button class="btn btn-success w-100">Save Diet Plan</button>

</form>

</div>

<hr class="my-5">

<h3 class="text-center mb-3">Diet History</h3>

<table class="table table-bordered table-striped shadow">

<thead class="table-dark">

<tr>

<th>Meal</th>
<th>Calories</th>
<th>Type</th>

</tr>

</thead>

<tbody>

<c:forEach items="${dietPlans}" var="d">

<tr>

<td>${d.mealName}</td>
<td>${d.calories}</td>
<td>${d.mealType}</td>

</tr>

</c:forEach>

</tbody>

</table>

</div>
<div class="text-center mt-3">
<a href="/dashboard" class="btn btn-primary w-100">Home</a>
</div>
</body>
</html>
