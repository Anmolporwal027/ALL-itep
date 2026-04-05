<%@page import="dto.dto"%><%@page import="dao.dao"%><%@page import="java.util.List"%>
<!DOCTYPE html>
<html>
<head>
<title>All Habits</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/stylle.css">
<style>
    .filter-form { margin-bottom: 20px; display: flex; align-items: center; gap: 10px; }
    .badge-high { background-color: #f72585; color: white; padding: 4px 8px; border-radius: 4px; font-size: 12px; }
    .badge-medium { background-color: #4361ee; color: white; padding: 4px 8px; border-radius: 4px; font-size: 12px; }
    .badge-low { background-color: #4cc9f0; color: white; padding: 4px 8px; border-radius: 4px; font-size: 12px; }
    .btn-plus { background: #2ec4b6; color: white; padding: 5px 10px; text-decoration: none; border-radius: 5px; font-weight: bold;}
    .btn-plus:hover { background: #20a094; }
</style>
<script>
	(()=>{
		window.history.forward();
	})();
</script>
</head>
<body>
    <jsp:include page="header.jsp" />
    <div class="container">
        <h2>Your Progress</h2>
        
        <!-- Filter Form -->
        <form action="ViewHabit.jsp" method="get" class="filter-form">
            <label>Filter by Category:</label>
            <select name="cat" onchange="this.form.submit()">
                <option value="All">Show All</option>
                <option value="Health" <%= "Health".equals(request.getParameter("cat"))?"selected":"" %>>Health</option>
                <option value="Work" <%= "Work".equals(request.getParameter("cat"))?"selected":"" %>>Work</option>
                <option value="Personal" <%= "Personal".equals(request.getParameter("cat"))?"selected":"" %>>Personal</option>
                <option value="Finance" <%= "Finance".equals(request.getParameter("cat"))?"selected":"" %>>Finance</option>
            </select>
        </form>

        <table>
            <thead>
                <tr>
                    <th>Habit Name</th>
                    <th>Category</th>
                    <th>Priority</th>
                    <th>Times Done</th>
                    <th>Status</th>
                    <th colspan="2">Actions</th>
                </tr>
            </thead>
            <tbody>
            <%
                String categoryFilter = request.getParameter("cat");
                if(categoryFilter == null) categoryFilter = "All";

                dao d = new dao(); 
                List<dto> list = d.getAllHabit(categoryFilter);
                
                for(dto habit : list){
                    String badgeClass = "badge-medium";
                    if("High".equals(habit.getPriority())) badgeClass = "badge-high";
                    if("Low".equals(habit.getPriority())) badgeClass = "badge-low";
            %>
                <tr>
                    <td>
                        <strong><%= habit.getHabit_name() %></strong><br>
                        <small style="color:#888"><%= habit.getDescription() %></small><br>
                        <a href="ViewLogs.jsp?id=<%= habit.getHabit_id() %>" style="font-size:11px; color:var(--primary);">View History</a>
                    </td>
                    <td>
                        <strong><%= habit.getCategory() %></strong><br>
                    </td>
                    <td>
                        <span class="<%= badgeClass %>"><%= habit.getPriority() %></span>
                    </td>
                    <td>
                        <strong style="font-size: 1.2em"><%= habit.getCount() %></strong>
                        <a href="TrackCount.jsp?id=<%= habit.getHabit_id() %>" class="btn-plus" title="Mark done +1">+</a>
                    </td>
                    <td><%= habit.isActive() ? " Active" : " Paused" %></td>
                    <td>
                        <a class="btn-edit" href="EditHabitForm.jsp?id=<%= habit.getHabit_id() %>">Edit</a>
                        <a class="btn-delete" href="DeleteHabit.jsp?id=<%= habit.getHabit_id() %>" onclick="return confirm('Delete this habit?')">Delete</a>
                    </td>
                </tr>
            <% } %>
            </tbody>
        </table>
    </div>
</body>
</html>