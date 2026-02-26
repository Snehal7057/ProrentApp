package org.techhub.controller;

import java.io.IOException;
import java.util.List;

import org.techhub.model.PropertyCategory;
import org.techhub.repo.CategoryRepo;
import org.techhub.repo.CategoryRepoImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/category")
public class CategoryServlet extends HttpServlet {

    private CategoryRepo repo = new CategoryRepoImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("text/plain");
        String action = req.getParameter("action");

        if ("add".equals(action)) {
            String name = req.getParameter("name");

            PropertyCategory c = new PropertyCategory();
            c.setCatname(name);

            resp.getWriter().print(
                repo.addCategory(c) ? "SUCCESS" : "FAIL"
            );
        }

        else if ("update".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            String name = req.getParameter("name");

            PropertyCategory c = new PropertyCategory();
            c.setCatid(id);
            c.setCatname(name);

            resp.getWriter().print(
                repo.updateCategory(c) ? "SUCCESS" : "FAIL"
            );
        }

        else if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            resp.getWriter().print(
                repo.deleteCategory(id) ? "SUCCESS" : "FAIL"
            );
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("application/json");

        List<PropertyCategory> list = repo.viewAllCategories();

        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            PropertyCategory c = list.get(i);
            json.append("{")
                .append("\"id\":").append(c.getCatid()).append(",")
                .append("\"name\":\"").append(c.getCatname()).append("\"")
                .append("}");
            if (i < list.size() - 1) json.append(",");
        }
        json.append("]");

        resp.getWriter().print(json.toString());
    }
}
