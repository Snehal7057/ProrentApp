package org.techhub.controller;

import java.io.IOException;
import java.util.List;

import org.techhub.model.Location;
import org.techhub.repo.CityRepo;
import org.techhub.repo.CityRepoImpl;
import org.techhub.repo.LocationRepo;
import org.techhub.repo.LocationRepoImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/location")
public class LocationServlet extends HttpServlet {

    private LocationRepo locationRepo = new LocationRepoImpl();
    private CityRepo cityRepo = new CityRepoImpl();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("text/plain");
        String action = req.getParameter("action");

        if ("add".equals(action)) {
            String locName = req.getParameter("locName");
            String cityName = req.getParameter("cityName");

            int cid = cityRepo.getCityIdByName(cityName);

            Location loc = new Location();
            loc.setLocname(locName);
            loc.setCid(cid);

            resp.getWriter().print(
                locationRepo.addLocation(loc) ? "SUCCESS" : "FAIL"
            );
        }

        else if ("update".equals(action)) {

            int id = Integer.parseInt(req.getParameter("id"));
            String locName = req.getParameter("locName");
            String cityName = req.getParameter("cityName"); 

            int cid = cityRepo.getCityIdByName(cityName);  

            Location loc = new Location();
            loc.setLocid(id);
            loc.setLocname(locName);
            loc.setCid(cid);                               

            resp.getWriter().print(
                locationRepo.updateLocation(loc) ? "SUCCESS" : "FAIL"
            );
        }


        else if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            resp.getWriter().print(
                locationRepo.deleteLocationById(id) ? "SUCCESS" : "FAIL"
            );
        }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("application/json");
        String city = req.getParameter("city");

        List<Location> list =
            (city == null)
            ? locationRepo.getAllLocation(null)
            : locationRepo.getLocationsByCityName(city);

        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            Location l = list.get(i);
            json.append("{")
                .append("\"id\":").append(l.getLocid()).append(",")
                .append("\"name\":\"").append(l.getLocname()).append("\",")
                .append("\"city\":\"").append(l.getCityName()).append("\"")
                .append("}");
            if (i < list.size() - 1) json.append(",");
        }
        json.append("]");

        resp.getWriter().print(json.toString());
    }

}
