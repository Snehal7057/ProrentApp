package org.techhub.controller;

import java.io.IOException;
import java.io.PrintWriter;

import org.techhub.model.AdminLogin;
import org.techhub.model.UserLogin;
import org.techhub.services.AdminService;
import org.techhub.services.AdminServiceImpl;
import org.techhub.services.UserLoginService;
import org.techhub.services.UserLoginServiceImpl;

import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/finalLogin")
@MultipartConfig
public class FinalLogin extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 🔴 Admin check
        AdminLogin admin = new AdminLogin();
        admin.setAdminusername(username);
        admin.setAdminpassword(password);

        AdminService adminService = new AdminServiceImpl();
        if (adminService.isEmployee(admin)) {
            out.print("ADMIN");   
            return;
        }

        UserLogin user = new UserLogin();
        user.setUsername(username);
        user.setPassword(password);

        UserLoginService userService = new UserLoginServiceImpl();
        if (userService.isUser(user)) {
            out.print("USER");    
        } else {
            out.print("FAIL");    
        }
    }
}
