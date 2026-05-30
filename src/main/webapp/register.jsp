<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Registration</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container">
<div class="row justify-content-center mt-5">

<div class="col-md-5">

<div class="card shadow">

<div class="card-header text-center bg-success text-white">
<h4>User Registration</h4>
</div>

<div class="card-body">

<form action="register" method="post">

<div class="mb-3">
<label class="form-label">Name</label>
<input type="text" name="name" class="form-control" placeholder="Enter name">
</div>

<div class="mb-3">
<label class="form-label">Email</label>
<input type="email" name="email" class="form-control" placeholder="Enter email">
</div>

<div class="mb-3">
<label class="form-label">Password</label>
<input type="password" name="password" class="form-control" placeholder="Enter password">
</div>

<div class="mb-3">
<label class="form-label">Age</label>
<input type="number" name="age" class="form-control" placeholder="Enter age">
</div>

<div class="mb-3">
<label class="form-label">Gender</label>
<select name="gender" class="form-select">
<option>Select Gender</option>
<option>Male</option>
<option>Female</option>
</select>
</div>

<div class="mb-3">
<label class="form-label">Weight</label>
<input type="number" name="weight" class="form-control" placeholder="Enter weight">
</div>

<div class="d-grid">
<button type="submit" class="btn btn-success">Register</button>
</div>

</form>

</div>
</div>

</div>
</div>
</div>

</body>
</html>

