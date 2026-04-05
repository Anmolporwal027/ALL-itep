<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>
</head>
<body>
	<jsp:include page="header.jsp"></jsp:include>
	<h2>Login Page</h2>
	<p>${message}</p>
	<form action="${pageContext.request.contextPath}/loginData" method="post">
		<input type="text" name="email" id="email" placeholder="enter email"/><br>
		<input type="password" name="password" id="password" placeholder="enter password"/><br>
		<input type="submit" placeholder="Login">
		<input type="reset" placeholder="reset">
	</form>
</body>
</html>