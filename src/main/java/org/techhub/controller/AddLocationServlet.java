package org.techhub.controller;

import java.io.IOException;

import org.techhub.model.Location;
import org.techhub.services.LocationService;
import org.techhub.services.LocationServiceImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addLocation")
public class AddLocationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("text/plain");

        String locname = req.getParameter("locname");
        int cid = Integer.parseInt(req.getParameter("cid"));

        Location loc = new Location();
        loc.setLocname(locname);
        loc.setCid(cid);

        LocationService service = new LocationServiceImpl();
        boolean result = service.addLocation(loc);

        resp.getWriter().print(result ? "SUCCESS" : "FAIL");
    }
}
