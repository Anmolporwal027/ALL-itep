<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<jsp:forward page="viewDataofParam.jsp">
		<jsp:param value="Anmol" name="username"/>
		<jsp:param value="anmol@1234" name="email"/>
		<jsp:param value="suwasra" name="address"/>
	</jsp:forward>
</body>
</html>