package org.techhub.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.techhub.services.CityService;
import org.techhub.services.CityServiceImpl;

@WebServlet("/deleteCity")
public class DeleteCityServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("text/plain");

        int cid = Integer.parseInt(req.getParameter("cid"));

        CityService service = new CityServiceImpl();
        boolean result = service.deleteCityById(cid);

        resp.getWriter().print(result ? "SUCCESS" : "FAIL");
    }
}
