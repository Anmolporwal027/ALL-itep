<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Param things</title>
</head>
<body>
	<% 
		String username = request.getParameter("username");
		String email = request.getParameter("email");
		String address = request.getParameter("address");
	%>
	<%= "Username : "+username+"\tEmail : "+email+"\taddress : "+address %>
</body>
</html>