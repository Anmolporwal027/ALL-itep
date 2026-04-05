<%@page import="com.springboot.entity.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>update form</title>
</head>
<body>
	<jsp:include page="pheader.jsp"></jsp:include>
	<% 
			String email = (String)session.getAttribute("email");
	%>
		<h2>Welcome <%=email%></h2>
		<h2>Update Form</h2>
	
	<%
		User u = (User)request.getAttribute("obj");
	%>
	
	<form action="${pageContext.request.contextPath}/updateUserData" method="post">
		<input type="hidden" name="uid" id="uid" value="<%= u.getUid()%>"><br>
		<input type="text" id="username" name="username" value="<%= u.getUsername() %>" placeholder="Enter Username"><br>
		<input type="email" id="email" name="email" value="<%= u.getEmail() %>" placeholder="Enter Email"><br>
		<input type="password" id="password" name="password" value="<%= u.getPassword() %>" placeholder="Enter Password"><br>
		<input type="radio" id="male" name="gender" value="male" <%= "male".equalsIgnoreCase(u.getGender())?"checked":"" %>>Male
		<input type="radio" id="female" name="gender" value="female" <%= "female".equalsIgnoreCase(u.getGender())?"checked":"" %>>Female<br>
		<% 
			String hobbies = u.getHobbies(); 
			if(hobbies.equalsIgnoreCase("Reading,Walking")){%>
				<input type="checkbox" id="reading" name="hobbies" value="Reading" checked>Reading
				<input type="checkbox" id="walking" name="hobbies" value="Walking" checked>Walking
			
		<%}else if(hobbies.equalsIgnoreCase("Reading")){ %>
				<input type="checkbox" id="reading" name="hobbies" value="Reading" checked>Reading
				<input type="checkbox" id="walking" name="hobbies" value="Walking">Walking
		<%} else if(hobbies.equalsIgnoreCase("Walking")){%>
				<input type="checkbox" id="reading" name="hobbies" value="Reading" >Reading
				<input type="checkbox" id="walking" name="hobbies" value="Walking" checked>Walking
		<%} %><br>
		<select id="subject"  name="subject">
				<option value="<%=u.getSubject() %>"><%=u.getSubject() %></option>
				<option value="C Language">C Language</option>
				<option value="Java">Java</option>
				<option value="Python">Python</option>
				<option value="React js">React js</option>
		</select><br>
		<button type="submit">Update</button>
			<button type="reset">Reset</button>
	</form>
</body>
</html>