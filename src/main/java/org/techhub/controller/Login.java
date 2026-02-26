package org.techhub.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import org.techhub.model.AdminLogin;
import org.techhub.services.AdminService;
import org.techhub.services.AdminServiceImpl;


@WebServlet("/login")
public class Login extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String adminusername = request.getParameter("username");
        String adminpassword = request.getParameter("password");

        AdminLogin add = new AdminLogin();
        add.setAdminusername(adminusername);
        add.setAdminpassword(adminpassword);

        AdminService adminservice = new AdminServiceImpl();
        boolean b = adminservice.isEmployee(add);

        if (b) {
            out.println("<p > Admin Login Successful</p>");
        } else {
            out.println("<p >Login Failed</p>");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
