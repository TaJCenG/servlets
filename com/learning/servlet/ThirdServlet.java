package com.learning.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class ThirdServlet
 */
@WebServlet("/Taj")
public class ThirdServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ThirdServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */

	public void service(ServletRequest request, ServletResponse response) throws ServletException,IOException{
		//Request-Processing-logic
		System.out.println("providing the service for the users");

		// 1. Set the response type to HTML
			response.setContentType("text/html");

		// 2. Use PrintWriter object  to send the response
			PrintWriter out = response.getWriter();
			out.println("<html><head><title>Output</title></head>");
			out.println("<body>");
			out.println("<h1 style='color:red'><marquee>Welcome to servlet coding...</marquee></h1>");
			out.println("</body>");
			out.println("</html>");

		// 3. Close the PrintWriter
			out.close();
	}

}
