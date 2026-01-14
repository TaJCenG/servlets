package com.learning.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class Request
 */
@WebServlet("/Request")
public class Request extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Request() {
    	System.out.println("Servlet instantiation...");
        // TODO Auto-generated constructor stub
    }
    
    static {
		System.out.println("Servlet loading....");
	}

	public void init() {
		System.out.println("Serlvet initialization....");
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("Request processing for POST type method....");

		System.out.println("Request  object implementation class is :: " + request.getClass().getName());
		System.out.println("Response object implementation class is :: " + response.getClass().getName());
		System.out.println();

		System.out.println("Request  object hashcode value is       :: " + request.hashCode());
		System.out.println("Response object hashcode value is       :: " + response.hashCode());
		System.out.println("Thread request object hashcode value is :: " + Thread.currentThread().hashCode());

		// getting the parameter from the client using html page name attribute
		String username = request.getParameter("username");
		String contactnumber = request.getParameter("contactnumber");
		String emailid = request.getParameter("emailid");

		// getting mulitple paramters from the client using html page name attribute
		String[] courses = request.getParameterValues("course");

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		out.println("<html><head><title>OUTPUT PAGE</title></head>");
		out.println("<body bgcolor='cyan' align='center'>");
		out.println("<h1 align='center'>Course Details of the Student is :: </h1>");
		out.println("<table border='1' align ='center'>");
		out.println("<tr><th>NAME    </th><td>" + username + "</td></tr>");
		out.println("<tr><th>NUMBER  </th><td>" + contactnumber + "</td></tr>");
		out.println("<tr><th>EMAILID </th><td>" + emailid + "</td></tr>");

		out.println("<tr>");
		out.println("<th>Course Selected</th>");
		out.println("<td>");
		for (String course : courses) {
			out.println(course + "<br/>");
		}
		out.println("</td>");
		out.println("</tr>");
		out.println("<tr><th>Request Object id:: </th><td>" + request.hashCode() + "</td></tr>");
		out.println("<tr><th>Response Object id:: </th><td>" + response.hashCode() + "</td></tr>");
		out.println("<tr><th>Thread Object id:: </th><td>" + Thread.currentThread().hashCode() + "</td></tr>");
		out.println("</table>");

		out.println("</body>");
		out.println("</html>");

		try {
			Thread.sleep(30000);// 30sec
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		// closing the repsonse object
		out.close();
	}

}
