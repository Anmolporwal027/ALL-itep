<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Upload data</title>
</head>
<body>
	<%@include file="header.jsp" %>
	<h2>Update Form </h2>
	<h2>${message}</h2>
	
	<form action="${pageContext.request.contextPath}/uploadFromData" method="post" enctype="multipart/form-data">
		<input type="text"
				name="username"
				id="username"
				placeholder="Enter UserName"
				required
		>
		<textarea
			name="description"
			id="description"
			placeholder="Enter Description"
			required
			rows="3"
			cols="21"
		></textarea> <br>
		
		<input
			type="file"
			name="file"
			id="filename"
			required
		> <br>
		
		<input
			type="submit"
			value="Upload"
		>
		
		<input
			type="reset"
			value="Reset"
		>
		<br>
		
	</form> 
</body>
</html>