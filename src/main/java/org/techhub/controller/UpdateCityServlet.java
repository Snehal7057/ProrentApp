package org.techhub.controller;

import java.io.IOException;

import org.techhub.model.City;
import org.techhub.services.CityService;
import org.techhub.services.CityServiceImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class UpdateCityServlet
 */
@WebServlet("/updateCity")
public class UpdateCityServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("text/plain");

        int cid = Integer.parseInt(req.getParameter("cid"));
        String name = req.getParameter("name");

        City city = new City();
        city.setCid(cid);
        city.setName(name);

        CityService service = new CityServiceImpl();
        boolean result = service.updateCityById(city);

        resp.getWriter().print(result ? "SUCCESS" : "FAIL");
    }
}

