package org.techhub.controller;

import java.io.IOException;
import java.util.List;

import org.techhub.model.City;
import org.techhub.services.CityService;
import org.techhub.services.CityServiceImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ViewCityServlet
 */
@WebServlet("/viewCity")
public class ViewCityServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("application/json");

        CityService service = new CityServiceImpl();
        List<City> list = service.getAllCities();

        StringBuilder json = new StringBuilder("[");
        for (City c : list) {
            json.append("{\"cid\":")
                .append(c.getCid())
                .append(",\"name\":\"")
                .append(c.getName())
                .append("\"},");
        }
        if (json.length() > 1) json.deleteCharAt(json.length() - 1);
        json.append("]");

        resp.getWriter().print(json.toString());
    }
}
