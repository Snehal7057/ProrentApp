package org.techhub.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/user")
public class UserServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		RequestDispatcher r=request.getRequestDispatcher("user.html");
		r.include(request, response);
		RequestDispatcher rd=request.getRequestDispatcher("about.html");
		rd.include(request, response);
		RequestDispatcher rm=request.getRequestDispatcher("contact.html");
		rm.include(request, response);
		RequestDispatcher rf=request.getRequestDispatcher("Footer.html");
		rf.include(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
