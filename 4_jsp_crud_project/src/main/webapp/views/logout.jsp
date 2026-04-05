<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Logging out...</title>
<script>
	(()=>{
		window.history.forward();
	})();
</script>
</head>
<body>
	<%
		session.removeAttribute("email");
		session.removeAttribute("message");
		
		session.invalidate();
		
	%>
	<jsp:forward page="../index.jsp"></jsp:forward>
</body>
</html>