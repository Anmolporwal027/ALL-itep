package controller;
import java.io.*;
import dao.UserDao;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String pass = request.getParameter("password");
        if (new UserDao().loginUser(email, pass)) {
            HttpSession session = request.getSession();
            session.setAttribute("email", email);
            response.sendRedirect("ProfileServlet");
        } else {
            PrintWriter out = response.getWriter();
            out.print("<script>alert('Invalid Credentials'); window.location='login.html';</script>");
        }
    }
}