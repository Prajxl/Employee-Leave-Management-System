<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Employee Login Form</h1>

<!-- Display error message -->
<%
String error = (String) request.getAttribute("error");
if(error != null){
%>
    <p style="color:red;"><%= error %></p>
<%
}
%>

	<form action="login" method="post">
		<label>Employee id : </label>
		<input type="number" name="eid"><br><br>
		<label>Password : </label>
		<input type="password" name="epassword"><br><br>
		<button type="submit">Login</button>
</form>
</body>
</html>