<%@page import="dto.dto"%><%@page import="dao.dao"%>
<!DOCTYPE html>
<html>
<head>
<title>Edit Habit</title>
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
    <%
        int id = Integer.parseInt(request.getParameter("id"));
        dao d = new dao();
        dto habit = d.getHabitById(id);
    %>
    <h3>Update Habit Details</h3>
    <form action="EditHabit.jsp" method="post">
        <input type="hidden" name="id" value="<%= habit.getHabit_id() %>">
        
        <label>Habit Name</label>
        <input type="text" name="habit" value="<%= habit.getHabit_name() %>" required>
        
        <label>Description</label>
        <textarea name="description"><%= habit.getDescription() %></textarea>
        
        <label>Category</label>
        <select name="category">
            <option value="Health" <%= habit.getCategory().equals("Health")?"selected":"" %>>Health</option>
            <option value="Work" <%= habit.getCategory().equals("Work")?"selected":"" %>>Work</option>
            <option value="Personal" <%= habit.getCategory().equals("Personal")?"selected":"" %>>Personal</option>
            <option value="Finance" <%= habit.getCategory().equals("Finance")?"selected":"" %>>Finance</option>
        </select>

        <label>Priority</label>
        <select name="priority">
            <option value="High" <%= "High".equals(habit.getPriority())?"selected":"" %>>High</option>
            <option value="Medium" <%= "Medium".equals(habit.getPriority())?"selected":"" %>>Medium</option>
            <option value="Low" <%= "Low".equals(habit.getPriority())?"selected":"" %>>Low</option>
        </select>
        
        <label>Frequency</label>
        <select name="frequency">
            <option value="Daily" <%= habit.getFrequency().equals("Daily")?"selected":"" %>>Daily</option>
            <option value="Weekly" <%= habit.getFrequency().equals("Weekly")?"selected":"" %>>Weekly</option>
        </select>

        <label>Status</label>
        <select name="active">
            <option value="true" <%= habit.isActive()?"selected":"" %>>Active</option>
            <option value="false" <%= !habit.isActive()?"selected":"" %>>Inactive/Paused</option>
        </select>

        <input type="submit" value="Update Habit">
    </form>
</div>
</body>
</html>