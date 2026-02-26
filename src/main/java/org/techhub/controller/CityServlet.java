package org.techhub.controller;

import java.io.IOException;
import java.io.PrintWriter;

import org.techhub.model.City;
import org.techhub.services.CityService;
import org.techhub.services.CityServiceImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addCity")
public class CityServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");

        if (name == null || name.isBlank()) {
            out.print("FAIL");
            return;
        }

        City city = new City();
        city.setName(name);

        CityService service = new CityServiceImpl();
        boolean result = service.isAddCity(city);

        out.print(result ? "SUCCESS" : "FAIL");
    }
}
