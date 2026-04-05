<%@page import="com.mysql.cj.Session"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Check</title>
<script>
	(()=>{
		window.history.forward();
	})();
</script>
</head>
<body>
	<%
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		if(email.equalsIgnoreCase("andrew@gmail.com") && password.equals("andrew@1234")){
			session.setAttribute("email", email);
			session.setAttribute("message","Welcome to Habit Tracker Application ");
	%>
	<jsp:forward page="ProfilePage.jsp"></jsp:forward>
	<%
		}else{
			out.println("<script>alert('Error While Login')</script>");	
	%>
	<jsp:forward page="login.jsp"></jsp:forward>
	<%
		}
	%>
</body>
</html>