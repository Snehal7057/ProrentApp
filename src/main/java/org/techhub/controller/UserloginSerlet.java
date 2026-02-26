package org.techhub.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import org.techhub.model.UserLogin;
import org.techhub.services.UserLoginService;
import org.techhub.services.UserLoginServiceImpl;

@WebServlet("/userlogin")
public class UserloginSerlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		UserLogin user=new UserLogin();
	
		user.setUsername(request.getParameter("username"));
		user.setPassword(request.getParameter("password"));
		UserLoginService u=new UserLoginServiceImpl();
		boolean b=u.isUser(user);
		
		if(b) {
			out.write("user login");
		}
		else {
			out.write("user login failed");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
