<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Profile Page</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/stylle.css">
<script>
	(()=>{
		window.history.forward();
	})();
</script>
</head>
<body>

	<jsp:include page="header.jsp" />
	<%
		String email = (String)session.getAttribute("email");
		String message = (String)session.getAttribute("message");
	%>
	<h2>Hello <%=email %></h2>
	<h3>&nbsp &nbsp &nbsp &nbsp &nbsp &nbsp<%=message %></h3>
</body>
</html>