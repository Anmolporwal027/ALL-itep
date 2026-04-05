<%@page import="dto.HabitLog"%><%@page import="dto.dto"%><%@page import="dao.dao"%><%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Habit History</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/stylle.css">
</head>
<body>
    <jsp:include page="header.jsp" />
    <div class="container">
        <%
            int id = Integer.parseInt(request.getParameter("id"));
            dao d = new dao();
            dto habit = d.getHabitById(id);
            List<HabitLog> logs = d.getLogsByHabitId(id);
        %>
        <h2>History for: <%= habit.getHabit_name() %></h2>
        <p>Total Completions: <strong><%= logs.size() %></strong></p>
        
        <table>
            <thead>
                <tr>
                    <th>Date & Time</th>
                    <th>Status</th>
                </tr>
            </thead>
            <tbody>
                <% if(logs.isEmpty()) { %>
                    <tr><td colspan="2">No logs found yet. Keep going!</td></tr>
                <% } else { 
                    for(HabitLog log : logs) { %>
                    <tr>
                        <td><%= log.getCompletedAt() %></td>
                        <td><span class="badge-low">Completed</span></td>
                    </tr>
                <% } } %>
            </tbody>
        </table>
        <br>
        <a href="ViewHabit.jsp" style="text-decoration:none; color:var(--primary);">← Back to Habits</a>
    </div>
</body>
</html>