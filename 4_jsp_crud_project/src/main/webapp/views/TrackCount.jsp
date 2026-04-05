<%@page import="dao.dao"%>
<%
    String idParam = request.getParameter("id");
    if(idParam != null) {
        int id = Integer.parseInt(idParam);
        dao daoObj = new dao();
        
        // 1. Increment the count in the habit table
        daoObj.incrementCount(id);
        
        // 2. Add a timestamp log in the habit_logs table
        daoObj.addLog(id);
        
        response.sendRedirect("ViewHabit.jsp");
    } else {
        out.print("Invalid ID");
    }
%>