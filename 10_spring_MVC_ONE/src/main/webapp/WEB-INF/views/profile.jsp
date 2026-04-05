<%@page import="org.springframework.web.context.annotation.SessionScope"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Profile JSP</title>
</head>
<body>
	<jsp:include page="pheader.jsp"></jsp:include>
	<%
		String email =(String) session.getAttribute("email");
	%>
	<h2>Welcome<%= email %></h2>
</body>
</html>