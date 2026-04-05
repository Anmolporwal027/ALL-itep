<%@ page language="java" contentType="text/html; charset=UTF-8" %>

<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<html>
<body>

<h2>Add Product</h2>

<form:form 
    action="${pageContext.request.contextPath}/saveProduct"
    method="post"
    modelAttribute="product">

    Name:
    <form:input path="name"/>
    <br><br>

    Category:
    <form:input path="category"/>
    <br><br>

    Description:
    <form:textarea path="description"/>
    <br><br>

    <input type="submit" value="Save Product"/>
</form:form>

</body>
</html>