<%@page import="dao.dao"%>
<%@page import="dto.dto"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Delete Habit</title>
</head>
<body>
	<%
		int id = Integer.parseInt(request.getParameter("id"));
	
		dto d = new dto();
		dao habit = new dao();
		int status = habit.deleteHabit(id);
		
		if(status == 1){
	%>
		<script>alert("Habit deleted successfully")</script>
	<%
		}else{
	%>
		<script>alert("Error while deleting habit !! ")</script>
	<% } %>
	<jsp:forward page="ViewHabit.jsp"></jsp:forward>
</body>
</html>