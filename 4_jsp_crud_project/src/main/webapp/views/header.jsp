<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>HABIT TRACKER</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/stylle.css">
<script>
	(()=>{
		window.history.forward();
	})();
</script>
</head>
<body>

<h2 id="app-title">JSP HABIT TRACKER</h2>

<div id="nav">
    <ul class="nav-list">
        <li><a href="${pageContext.request.contextPath}/views/ProfilePage.jsp">Home</a></li>
        <li><a href="${pageContext.request.contextPath}/views/AddHabit.jsp">Add Habit</a></li>
        <li><a href="${pageContext.request.contextPath}/views/ViewHabit.jsp">View Habits</a></li>
        <li><a href="${pageContext.request.contextPath}/views/logout.jsp">Logout</a></li>
    </ul>
</div>

</body>
</html>
