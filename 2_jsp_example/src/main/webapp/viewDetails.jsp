<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	main.Student obj = new main.Student();
	 <!-- request scope -->
	<jsp:useBean id="obj1" class="main.Student" scope="request"/>
	<!-- “Match request parameter names with bean setter methods and set values automatically.” -->
	<jsp:setProperty name="obj1" property="*"/>
	
	
	<h2>Details... : </h2>
	<b>Username : <jsp:getProperty name="obj1" property="username"/> </b><br>
	<b>Email : <jsp:getProperty name="obj1" property="email"/> </b><br>
	<b>Password : <jsp:getProperty name="obj1" property="password"/> </b><br>

	<jsp:forward page="viewAnother.jsp"></jsp:forward>
</body>
</html>