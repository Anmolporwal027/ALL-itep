package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ServletDemo3 extends HttpServlet{
	@Override 
	 public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		 response.setContentType("text/html");
		 PrintWriter out =  response.getWriter();
		 out.println("<h2>Servlet Created by extending Http servlet</h2>");
	 }
	

}