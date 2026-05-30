<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
     <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>workout</title>
</head>
<body>
<h2>Workout Log</h2>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container mt-5">

<h2 class="text-center mb-4">🏋 Workout Log</h2>

<div class="card shadow p-4">

<form action="saveWorkout" method="post">

<div class="mb-3">
<label class="form-label">Workout Name</label>
<input type="text" name="workoutName" class="form-control" placeholder = " enter your choice" required>
</div>

<div class="mb-3">
<label class="form-label">Type</label>
<select name="workoutType" class="form-select">
<option>Cardio</option>
<option>Strength</option>
<option>Yoga</option>
<option>WarmUp</option>
<option>Heavy</option>

</select>
</div>

<div class="mb-3">
<label class="form-label">Duration (Minutes)</label>
<input type="number" name="duration" class="form-control" placeholder = "Enter workout time" required>
</div>

<div class="mb-3">
<label class="form-label">Date</label>
<input type="date" name="date" class="form-control" required>
</div>

<button type="submit" class="btn btn-primary w-100">
Save Workout
</button>

<div class="text-center mt-3">
<a href="/dashboard" class="btn btn-primary w-100">Home</a>
</div>
</form>

</div>

<hr class="my-5">

<h3 class="text-center mb-3">Workout History</h3>

<table class="table table-bordered table-striped shadow">

<thead class="table-dark">

<tr>
<th>Name</th>
<th>Type</th>
<th>Duration (min)</th>
</tr>

</thead>

<tbody>

<c:forEach items="${workouts}" var="w">

<tr>

<td>${w.workoutName}</td>
<td>${w.workoutType}</td>
<td>${w.duration}</td>

</tr>

</c:forEach>

</tbody>

</table>

</div>

</body>
</html>