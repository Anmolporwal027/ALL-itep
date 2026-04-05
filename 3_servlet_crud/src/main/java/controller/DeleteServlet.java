package controller;

import java.io.IOException; 
import java.io.PrintWriter;

import dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet{
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		System.out.println("Servlet hit delete ");
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
        int id = Integer.parseInt(request.getParameter("id"));

        UserDao dao = new UserDao();
        int i = dao.deleteProductById(id);
        if(i==1) {
        	out.println("Product Deleted Succesfully");
        }
        else if(i==2) {
        	out.println("Error while Deleting data");
        }
        response.sendRedirect("ViewAllProduct");
	}
}