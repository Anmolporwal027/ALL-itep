<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome file</title>
</head>
<body>
	<% String email = (String)session.getAttribute("email"); %>
	<%= "Welcome "+email%>
	<a href="index2.jsp">Go Back</a>
</body>
</html>