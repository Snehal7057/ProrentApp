package org.techhub.controller;
import java.io.IOException;
import java.util.List;

import org.techhub.model.LocationProperty;
import org.techhub.model.PropertyCityWise;
import org.techhub.model.PropertyMaster;
import org.techhub.repo.CategoryRepo;
import org.techhub.repo.CategoryRepoImpl;
import org.techhub.repo.CityRepo;
import org.techhub.repo.CityRepoImpl;
import org.techhub.repo.LocationRepo;
import org.techhub.repo.LocationRepoImpl;
import org.techhub.repo.PropertyRepo;
import org.techhub.repo.PropertyRepoImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/property")
public class PropertyServlet extends HttpServlet {

    private PropertyRepo propRepo = new PropertyRepoImpl();
    private CityRepo cityRepo = new CityRepoImpl();
    private LocationRepo locRepo = new LocationRepoImpl();
    private CategoryRepo catRepo = new CategoryRepoImpl();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("text/plain");
        String action = req.getParameter("action");

        if ("add".equals(action)) {

            String propName = req.getParameter("propName");
            String address = req.getParameter("address");
            String cityName = req.getParameter("city");
            String locName = req.getParameter("location");
            int catid = Integer.parseInt(req.getParameter("catid"));

            int cid = cityRepo.getCityIdByName(cityName);
            int locid = locRepo.getLocationIdByNameAndCity(locName, cid);

            PropertyMaster p = new PropertyMaster();
            p.setPropname(propName);
            p.setAddress(address);
            p.setLocid(locid);
            p.setCatid(catid);

            resp.getWriter().print(propRepo.addProperty(p) ? "SUCCESS" : "FAIL");
        }

        else if ("update".equals(action)) {

            int pid = Integer.parseInt(req.getParameter("id"));
            String propName = req.getParameter("propName");

            PropertyMaster p = new PropertyMaster();
            p.setPid(pid);
            p.setPropname(propName);

            resp.getWriter().print(
                propRepo.updatePropertyUsingid(p) ? "SUCCESS" : "FAIL"
            );
        }

        else if ("delete".equals(action)) {
            int pid = Integer.parseInt(req.getParameter("id"));
            resp.getWriter().print(
                propRepo.deletePropertyUsingid(pid) ? "SUCCESS" : "FAIL"
            );
        }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("application/json");

        String city = req.getParameter("city");
        StringBuilder json = new StringBuilder("[");

        if (city != null && !city.trim().isEmpty()) {

            // 🔹 CITY WISE
            List<PropertyCityWise> list = propRepo.viewPropertyCityWise(city);

            for (int i = 0; i < list.size(); i++) {
                PropertyCityWise p = list.get(i);

                json.append("{")
                    .append("\"id\":").append(p.getPid()).append(",")
                    .append("\"name\":\"").append(p.getPropname()).append("\",")
                    .append("\"city\":\"").append(p.getCityName()).append("\",")
                    .append("\"location\":\"").append(p.getLocname()).append("\",")
                    .append("\"category\":\"").append(p.getCatname()).append("\"")
                    .append("}");

                if (i < list.size() - 1) json.append(",");
            }

        } else {

            // 🔹 ALL PROPERTIES (MAIN PAGE)
            List<LocationProperty> list = propRepo.viewPropertiesLocationWise();

            for (int i = 0; i < list.size(); i++) {
                LocationProperty p = list.get(i);

                json.append("{")
                    .append("\"id\":").append(p.getPid()).append(",")
                    .append("\"name\":\"").append(p.getPropname()).append("\",")
                    .append("\"city\":\"").append(p.getCityName()).append("\",")
                    .append("\"location\":\"").append(p.getLocname()).append("\",")
                    .append("\"category\":\"").append(p.getCatname()).append("\"")
                    .append("}");

                if (i < list.size() - 1) json.append(",");
            }
        }

        json.append("]");
        resp.getWriter().print(json.toString());
    }
}