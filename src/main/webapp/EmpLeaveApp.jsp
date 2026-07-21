<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Registered Successfully</h1>
<h1>Employee Leave Application</h1>
	<form action="LeaveForm" method="post">
		<label>Employee Id : ${emp.eid} </label><br><br>
		<label>Leave Type : </label>
		<input type="text" name="type"><br><br>
		<label>Start Date : </label>
		<input type="date" name="sdate"><br><br>
		<label>End Date  : </label>
		<input type="date" name="edate"><br><br>
		<button type="submit">Submit</button>
</form>
</body>
</html>