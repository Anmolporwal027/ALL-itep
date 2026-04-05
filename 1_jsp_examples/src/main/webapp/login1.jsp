<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login check </title>
</head>
<body>
	<%
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		if(email.equals("anmol@gmail.com") && password.equals("anmol@1234")){
			pageContext.setAttribute("email", email,PageContext.SESSION_SCOPE);
			response.sendRedirect("welcome1.jsp");
		}
		else{
			response.sendRedirect("login1.jsp");
		}
	%>
</body>
</html>