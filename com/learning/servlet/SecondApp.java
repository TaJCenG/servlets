package com.learning.servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class SecondApp
 */
@WebServlet("/SecondApp")
public class SecondApp extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
	static {
		System.out.println("Servlet loading....");
	}

	public SecondApp() {
		System.out.println("Servlet instantiation...");
	}

	@Override
	public void init(ServletConfig config) throws ServletException {
		System.out.println("Servlet Initalisation using init(SerlvetConfig config)");
	}
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ServletConfig config = getServletConfig();
		System.out.println("Config object is :: " + config);

		// 1. Set the resonse type
		response.setContentType("text/html");
		
		// 2. Getting the PrintWriter object to send the response
		PrintWriter out = response.getWriter();

		// 3. Setting the html page to write the response
		out.println("<html><head><title>Output</title></head>");
		out.println("<body>");
		out.println("<h1>Getting the reponse for GET request type</h1>");
		out.println("</body>");
		
		out.println("</html>");

		// 4. close the response object
		out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		// 2. Getting the PrintWriter object to send the response
		PrintWriter out = response.getWriter();
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		// 3. Setting the html page to write the response
		out.println("<html><head><title>Output</title></head>");
		out.println("<body>");
		out.println("<h1>Getting the reponse for POST request type</h1>");
		out.println("<table border='1' align ='center'>");
		out.println("<tr><th>NAME :   </th><td>" + username + "</td></tr>");
		out.println("<tr><th>password : </th><td>" + password + "</td></tr>");
		out.println("</table>");
		out.println("</body>");
		out.println("</html>");

		// 4. close the response object
		out.close();
	}

}
