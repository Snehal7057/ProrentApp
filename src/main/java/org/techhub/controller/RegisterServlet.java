package org.techhub.controller;

import java.io.IOException;

import org.techhub.model.UserLogin;
import org.techhub.services.RegisterUserService;
import org.techhub.services.RegisterUserServiceImpl;

import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/reg")
@MultipartConfig
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/plain");

        String name     = request.getParameter("name");
        String email    = request.getParameter("email");
        String contact  = request.getParameter("contact");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // ✅ 1️⃣ NULL / EMPTY CHECK (MANDATORY)
        if (name == null || email == null || contact == null ||
            username == null || password == null ||
            name.isBlank() || email.isBlank() ||
            contact.isBlank() || username.isBlank() || password.isBlank()) {

            response.getWriter().print("FAIL");
            return;
        }

        RegisterUserService service = new RegisterUserServiceImpl();

        // ✅ 2️⃣ USER ALREADY EXISTS CHECK
        if (service.isUserExists(username)) {
            response.getWriter().print("EXISTS"); // EXACT STRING
            return;
        }

        // ✅ 3️⃣ ADD USER
        UserLogin user = new UserLogin(name, email, contact, username, password);
        boolean result = service.isAdduser(user);

        // ✅ 4️⃣ FINAL RESPONSE
        response.getWriter().print(result ? "SUCCESS" : "FAIL");
    }
}
