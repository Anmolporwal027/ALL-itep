<%@page import="dao.dao"%><%@page import="dto.dto"%>
<%
    String habit = request.getParameter("habit");
    String desc = request.getParameter("description");
    String cat = request.getParameter("category");
    String freq = request.getParameter("frequency");
    String prio = request.getParameter("priority"); // New

    if(habit == null || habit.trim().length() < 3 ||
    		   desc == null || desc.trim().length() < 10 ||
    		   cat == null || cat.trim().isEmpty() ||
    		   freq== null || freq.trim().isEmpty()) {

    		    out.println("<script>alert('Invalid input. Please fill all fields correctly.');</script>");
    		    RequestDispatcher rd = request.getRequestDispatcher("/views/AddHabit.jsp");
    		    rd.include(request, response);
    		    return;
    		}
    if(habit != null && !habit.trim().isEmpty()){
        dto d = new dto();
        d.setHabit_name(habit);
        d.setDescription(desc);
        d.setCategory(cat);
        d.setFrequency(freq);
        d.setPriority(prio); // New
        d.setActive(true);

        dao daoObj = new dao();
        int status = daoObj.addHabit(d);

        if(status > 0){
            out.print("<script>alert('Habit Added!'); window.location='ViewHabit.jsp';</script>");
        }
    }
%>