<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Add Habit</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/stylle.css">
<script>
	(()=>{
		window.history.forward();
	})();
</script>
</head>
<body>
    <jsp:include page="header.jsp" />
    <div class="container">
        <h2>Create a New Habit</h2>
        <form action="<%=request.getContextPath()%>/views/AddHabitData.jsp" method="post">
            <label>Habit Name</label>
            <input type="text" name="habit" placeholder="e.g. Drink Water" required>
            
            <label>Description</label>
            <textarea name="description" placeholder="Why do you want to do this?"></textarea>
            
            <label>Category</label>
            <select name="category">
                <option value="Health">Health</option>
                <option value="Work">Work</option>
                <option value="Personal">Personal</option>
                <option value="Finance">Finance</option>
            </select>
            
            <label>Priority</label>
            <select name="priority">
                <option value="High">High (Important)</option>
                <option value="Medium" selected>Medium</option>
                <option value="Low">Low</option>
            </select>
            
            <label>Frequency</label>
            <select name="frequency">
                <option value="Daily">Daily</option>
                <option value="Weekly">Weekly</option>
            </select>
            
            <input type="submit" value="Start Tracking">
        </form>
    </div>
</body>
</html>