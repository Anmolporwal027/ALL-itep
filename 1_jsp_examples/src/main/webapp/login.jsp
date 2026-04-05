<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
	<title>Login Page</title>
</head>
<body>
	<%
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		if(email.equals("anmol@gmail.com") && password.equals("anmol@1234")){
//			Store the user’s email on the server so it can be used on other pages after login.
			session.setAttribute("email", email);
			response.sendRedirect("welcome.jsp");
		}
		else{
			response.sendRedirect("index2.jsp");
		}
	%>
</body>
</html>