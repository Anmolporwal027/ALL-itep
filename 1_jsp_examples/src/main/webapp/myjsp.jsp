<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Config Example</title>
</head>
<body>
	<%
		String driver = config.getInitParameter("driver");
		out.println(driver);
		String project = application.getInitParameter("project");
		out.println(project);
	%>
</body>
</html>