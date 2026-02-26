package org.techhub.repo;

import java.util.ArrayList;
import java.util.List;

import org.techhub.dbconfig.DBInitialize;
import org.techhub.model.LocationProperty;
import org.techhub.model.PropertyCategoryWise;
import org.techhub.model.PropertyCityWise;
import org.techhub.model.PropertyMaster;
import org.techhub.model.PropertySearchResult;

public class PropertyRepoImpl extends DBInitialize implements PropertyRepo {

    /* ================= ADD PROPERTY ================= */
    @Override
    public boolean addProperty(PropertyMaster propMaster) {
        try {
            stmt = conn.prepareStatement(
                "INSERT INTO propertymaster (Propname, Address, Locid, Catid) " +
                "VALUES (?, ?, ?, ?)"
            );

            stmt.setString(1, propMaster.getPropname());
            stmt.setString(2, propMaster.getAddress());
            stmt.setInt(3, propMaster.getLocid());
            stmt.setInt(4, propMaster.getCatid());

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Add Property Error : " + e);
        }
        return false;
    }

    /* ================= CITY WISE PROPERTIES ================= */
    @Override
    public List<PropertyCityWise> viewPropertyCityWise(String cityName) {

        List<PropertyCityWise> list = new ArrayList<>();

        try {
            stmt = conn.prepareStatement(
                "SELECT pm.Pid, c.Name AS cityName, l.locname, " +
                "pm.Propname, pm.Address, pc.Catname " +
                "FROM city c " +
                "JOIN location l ON c.cid = l.cid " +
                "JOIN propertymaster pm ON l.locid = pm.locid " +
                "JOIN propcategory pc ON pm.Catid = pc.Catid " +
                "WHERE c.Name = ?"
            );

            stmt.setString(1, cityName);
            rs = stmt.executeQuery();

            while (rs.next()) {
                PropertyCityWise p = new PropertyCityWise();
                p.setPid(rs.getInt("Pid"));
                p.setCityName(rs.getString("cityName"));
                p.setLocname(rs.getString("locname"));
                p.setPropname(rs.getString("Propname"));
                p.setAddress(rs.getString("Address"));
                p.setCatname(rs.getString("Catname"));
                list.add(p);
            }

        } catch (Exception e) {
            System.out.println("City Wise Property Error : " + e);
        }
        return list;
    }

    /* ================= ALL PROPERTIES (MAIN PAGE) ================= */
    @Override
    public List<LocationProperty> viewPropertiesLocationWise() {

        List<LocationProperty> list = new ArrayList<>();

        try {
            stmt = conn.prepareStatement(
                "SELECT pm.Pid, c.Name AS cityName, l.locname, " +
                "pm.Propname, pm.Address, pc.Catname " +
                "FROM city c " +
                "JOIN location l ON c.cid = l.cid " +
                "JOIN propertymaster pm ON l.locid = pm.locid " +
                "JOIN propcategory pc ON pm.Catid = pc.Catid"
            );

            rs = stmt.executeQuery();

            while (rs.next()) {
                LocationProperty lp = new LocationProperty();
                lp.setPid(rs.getInt("Pid"));
                lp.setCityName(rs.getString("cityName"));
                lp.setLocname(rs.getString("locname"));
                lp.setPropname(rs.getString("Propname"));
                lp.setAddress(rs.getString("Address"));
                lp.setCatname(rs.getString("Catname"));
                list.add(lp);
            }

        } catch (Exception e) {
            System.out.println("View All Property Error : " + e);
        }
        return list;
    }

    /* ================= DELETE PROPERTY ================= */
    @Override
    public boolean deletePropertyUsingid(int id) {
        try {
            stmt = conn.prepareStatement(
                "DELETE FROM propertymaster WHERE Pid = ?"
            );
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Delete Property Error : " + e);
        }
        return false;
    }

    /* ================= UPDATE PROPERTY ================= */
    @Override
    public boolean updatePropertyUsingid(PropertyMaster model) {
        try {
            stmt = conn.prepareStatement(
                "UPDATE propertymaster SET Propname = ? WHERE Pid = ?"
            );
            stmt.setString(1, model.getPropname());
            stmt.setInt(2, model.getPid());
            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update Property Error : " + e);
        }
        return false;
    }

    /* ================= CATEGORY WISE (OPTIONAL) ================= */
    @Override
    public List<PropertyCategoryWise> viewAllPropertiesCategoryWise() {

        List<PropertyCategoryWise> list = new ArrayList<>();

        try {
            stmt = conn.prepareStatement(
                "SELECT pc.Catname, pm.Propname, pm.Address, l.locname " +
                "FROM propcategory pc " +
                "JOIN propertymaster pm ON pc.Catid = pm.Catid " +
                "JOIN location l ON pm.locid = l.locid " +
                "ORDER BY pc.Catname"
            );

            rs = stmt.executeQuery();

            while (rs.next()) {
                PropertyCategoryWise p = new PropertyCategoryWise();
                p.setCatname(rs.getString("Catname"));
                p.setPropname(rs.getString("Propname"));
                p.setAddress(rs.getString("Address"));
                p.setLocname(rs.getString("locname"));
                list.add(p);
            }

        } catch (Exception e) {
            System.out.println("Category Wise Property Error : " + e);
        }
        return list;
    }

@Override
public List<PropertySearchResult> searchProperties(
        String city, String location, String category) {

    List<PropertySearchResult> list = new ArrayList<>();

    try {
        stmt = conn.prepareStatement(
            "SELECT pm.Pid, pm.Propname, pm.Address, " +
            "l.locname, c.Name, pc.Catname, " +
            "o.OwnerName, o.Email, o.Contact " +
            "FROM propertymaster pm " +
            "JOIN location l ON pm.Locid = l.locid " +
            "JOIN city c ON l.cid = c.cid " +
            "JOIN propcategory pc ON pm.Catid = pc.Catid " +
            "JOIN owner o ON pm.OwnerId = o.OwnerId " +
            "WHERE c.Name=? AND l.locname=? AND pc.Catname=?"
        );

        stmt.setString(1, city);
        stmt.setString(2, location);
        stmt.setString(3, category);

        rs = stmt.executeQuery();

        while (rs.next()) {
            PropertySearchResult p = new PropertySearchResult();
            p.setPid(rs.getInt(1));
            p.setPropname(rs.getString(2));
            p.setAddress(rs.getString(3));
            p.setLocation(rs.getString(4));
            p.setCity(rs.getString(5));
            p.setCategory(rs.getString(6));

            // 🔥 OWNER INFO
            p.setOwnerName(rs.getString(7));
            p.setOwnerEmail(rs.getString(8));
            p.setOwnerContact(rs.getString(9));

            list.add(p);
        }

    } catch (Exception e) {
        System.out.println("Error: " + e);
    }

    return list;
}
}