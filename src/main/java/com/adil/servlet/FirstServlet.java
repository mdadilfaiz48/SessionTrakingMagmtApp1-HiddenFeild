package com.adil.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/firsturl")
public class FirstServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;

	 public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 
		 PrintWriter out = response.getWriter();
		 response.setContentType("text/html");
		 
		 // read form data
		 String name = request.getParameter("pname");
		 String fname = request.getParameter("fname");
		 String addrs = request.getParameter("address");
		 String ms = request.getParameter("ms");
		 
		 // generate dynamic form based on marital status
		 
		 if(ms.equalsIgnoreCase("married")) {
			 
			 out.println("<form action='secondurl' method='post'>");
			 out.println("<table align='center' bgcolor='pink'>");
			 out.println("<tr><td>spouse name :</td><td><input type='text' name='f2t1'></td></tr>");
			 out.println("<tr><td>No of kids :</td><td><input type='text' name='f2t1'></td></tr>");
			 out.println("<tr><td><input type='submit' value='register'></td><td><input type='submit' value='cancel'></td></tr>");
			 out.println("</table>");
			 out.println("<input type='hidden' name='hname' value='"+name+"'>");
			 out.println("<input type='hidden' name='hfname' value='"+fname+"'>");
			 out.println("<input type='hidden' name='haddrs' value='"+addrs+"'>");
			 out.println("<input type='hidden' name='hms' value='"+ms+"'>");
			 out.println("</form>");
			 
			 
		 }
		  
		 else {
			 out.println("<form action='secondurl' method='post'>");
			 out.println("<table align='center' bgcolor='pink'>");
			 out.println("<tr><td>why do you want to marry :</td><td><input type='text' name='f2t1'></td></tr>");
			 out.println("<tr><td>when do u want to marry :</td><td><input type='text' name='f2t2'></td></tr>");
			 out.println("<tr><td><input type='submit' value='register'></td><td><input type='submit' value='cancel'></td></tr>");
			 out.println("</table>");
			 out.println("<input type='hidden' name='hname' value='"+name+"'>");
			 out.println("<input type='hidden' name='hfname' value='"+fname+"'>");
			 out.println("<input type='hidden' name='haddrs' value='"+addrs+"'>");
			 out.println("<input type='hidden' name='hms' value='"+ms+"'>");
			 out.println("</form>");
		 }
		 //close stream
		 out.close();
		 
		  
		 
		
		 
	 }
	 
	 public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 
		 		 doGet(request, response);
	
		 
	 }

}
