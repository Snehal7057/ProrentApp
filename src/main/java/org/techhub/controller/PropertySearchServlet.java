package org.techhub.controller;

import java.io.IOException;
import java.util.List;

import org.techhub.model.PropertySearchResult;
import org.techhub.repo.PropertyRepo;
import org.techhub.repo.PropertyRepoImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/searchProperty")
public class PropertySearchServlet extends HttpServlet {

    private PropertyRepo repo = new PropertyRepoImpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("application/json");

        String city = req.getParameter("city");
        String location = req.getParameter("location");
        String category = req.getParameter("category");

        List<PropertySearchResult> list =
            repo.searchProperties(city, location, category);

        StringBuilder json = new StringBuilder("[");

        for (int i = 0; i < list.size(); i++) {
            PropertySearchResult p = list.get(i);

            json.append("{")
                .append("\"id\":").append(p.getPid()).append(",")
                .append("\"name\":\"").append(p.getPropname()).append("\",")
                .append("\"address\":\"").append(p.getAddress()).append("\",")
                .append("\"city\":\"").append(p.getCity()).append("\",")
                .append("\"location\":\"").append(p.getLocation()).append("\",")
                .append("\"category\":\"").append(p.getCategory()).append("\",")

                // 🔥 OWNER DETAILS
                .append("\"ownerName\":\"").append(p.getOwnerName()).append("\",")
                .append("\"ownerEmail\":\"").append(p.getOwnerEmail()).append("\",")
                .append("\"ownerContact\":\"").append(p.getOwnerContact()).append("\"")
                .append("}");

            if (i < list.size() - 1) json.append(",");
        }

        json.append("]");
        resp.getWriter().print(json.toString());
    }
}
