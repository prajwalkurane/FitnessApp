<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Fitness Dashboard</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">

<style>

body{
background:#f4f6f9;
}

.card{
border-radius:15px;
}

.navbar{
background:#0d6efd;
}

.navbar a{
color:white;
margin-right:20px;
text-decoration:none;
font-weight:500;
}

</style>

</head>

<body>

<!-- HEADER -->

<nav class="navbar p-3">

<h4 class="text-white">Fitness Tracker</h4>

<div>

<a href="/dashboard">Home</a>
<a href="/workout">Workout</a>
<a href="/diet">Diet</a>
<a href="/plan">Plans</a>
<a href="/bmi">BMI</a>

</div>

</nav>

<div class="container mt-4">

<!-- Greeting -->

<div class="mb-4">

<h3>Good Morning, ${user.name}</h3>
<p>Keep pushing your limits 💪</p>

</div>

<!-- STATS GRID -->

<div class="row g-3">

<div class="col-md-3">

<div class="card p-3 text-center">

<h5>Calories</h5>
<h3>1200</h3>

</div>

</div>

<div class="col-md-3">

<div class="card p-3 text-center">

<h5>Steps</h5>
<h3>5400</h3>

</div>

</div>

<div class="col-md-3">

<div class="card p-3 text-center">

<h5>Workout Time</h5>
<h3>45 min</h3>

</div>

</div>

<div class="col-md-3">

<div class="card p-3 text-center">

<h5>Water</h5>
<h3>2.5 L</h3>

</div>

</div>

</div>

<!-- TODAY WORKOUT -->

<div class="card mt-4 p-4">

<h4>Today's Workout</h4>

<p>Full Body Strength Training</p>

<div class="progress">

<div class="progress-bar" style="width:60%"></div>

</div>

<br>

<a href="/workout" class="btn btn-primary">Start Workout</a>

</div>

</div>

</body>

</html>