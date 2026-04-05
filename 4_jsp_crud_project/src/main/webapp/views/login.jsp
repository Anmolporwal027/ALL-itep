<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login form</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/stylle.css">
<script>
	(()=>{ 
		window.history.forward();
	})();
</script>
</head>

<body>

<jsp:include page="loginheader.jsp" />

<h2>Login Form</h2>

<form action="LoginData.jsp" method="post">
    <input type="email" name="email" id="email"
           placeholder="Enter Email" required>

    <input type="password" name="password" id="password"
           placeholder="Enter password" required>

    <input type="submit" value="login">
</form>

</body>
</html>
