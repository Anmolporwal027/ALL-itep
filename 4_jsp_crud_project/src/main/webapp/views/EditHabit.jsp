<%@page import="dto.dto"%>
<%@page import="dao.dao"%>
<%
    int id = Integer.parseInt(request.getParameter("id"));
    String habit = request.getParameter("habit");
    String desc = request.getParameter("description");
    String cat = request.getParameter("category");
    String freq = request.getParameter("frequency");
    String prio = request.getParameter("priority");
    boolean active = Boolean.parseBoolean(request.getParameter("active"));

    if(habit == null || habit.trim().length() < 3 ||
 		   desc == null || desc.trim().length() < 10 ||
 		   cat == null || cat.trim().isEmpty() ||
 		   freq== null || freq.trim().isEmpty()) {

 		    out.println("<script>alert('Invalid input. Please fill all fields correctly.');</script>");
 		    RequestDispatcher rd = request.getRequestDispatcher("EditHabitForm.jsp");
 		    rd.include(request, response);
 		    return;
 		}
    
    dto h = new dto();
    h.setHabit_id(id);
    h.setHabit_name(habit);
    h.setDescription(desc);
    h.setCategory(cat);
    h.setFrequency(freq);
    h.setPriority(prio); // New
    h.setActive(active);

    dao d = new dao();
    if(d.updateById(h) > 0){
        out.print("<script>alert('Updated!'); window.location='ViewHabit.jsp';</script>");
    }
%>