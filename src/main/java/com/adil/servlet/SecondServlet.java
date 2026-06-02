package com.adil.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/secondurl")
public class SecondServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// set content type
		response.setContentType("text/html");
		// printWriter
		PrintWriter out = response.getWriter();

		// read form1 data
		String pname = request.getParameter("hname");
		String fname = request.getParameter("hfname");
		String addrs = request.getParameter("haddrs");
		String ms = request.getParameter("hms");

		// read form2 data
		String f2t1 = request.getParameter("f2t1");
		String f2t2 = request.getParameter("f2t2");

		// display form1 and form2 data
		out.println("<h1 style='color:red;text-align:center'>form1 and form2 data</h1>");

		out.println("<br><b> form1/request1 data ::" + pname + "...." + fname + "...." + addrs + "...." + ms + "</b>");
		out.println("<br><b> form2/request2 data ::" + f2t1 + "...." + f2t2 + "</b>");
		// add hyper link
		out.println("<br><a href='person_details.html'>home</a>");
		// close stream
		out.close();

	}

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doGet(request, response);
	}

}
