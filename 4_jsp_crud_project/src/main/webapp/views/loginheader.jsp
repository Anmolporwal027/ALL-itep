<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>HABIT TRACKER</title>
<!--  <link rel="stylesheet" href="css/style.css">-->
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/stylle.css">
<script>
	(()=>{
		window.history.forward();
	})();
</script>
</head>
<body>
	<blockquote>
			<h2>JSP HABIT TRACKER</h2>
			<div id="nav">
				<ul>
					<li><a href="<%= request.getContextPath() %>/index.jsp">Home</a></li>
					<li><a href="<%= request.getContextPath() %>/login.jsp">Login</a></li>
					<li><a href="">About</a></li>
					<li><a href="">Contact</a></li>
				</ul>
			</div>
		</blockquote>
</body>
</html>