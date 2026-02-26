package org.techhub.repo;

import java.util.ArrayList;
import java.util.List;

import org.techhub.dbconfig.DBInitialize;
import org.techhub.model.City;
import org.techhub.model.Location;

public class LocationRepoImpl extends DBInitialize implements LocationRepo {
	private List<Location>list;
	@Override
	public boolean addLocation(Location location) {
		try {
			stmt=conn.prepareStatement("insert into location values('0',?,?)");
			stmt.setString(1, location.getLocname());
			stmt.setInt(2, location.getCid());
			int value=stmt.executeUpdate();
			return value>0?true:false;
			
		} catch (Exception e) {
			System.out.println("Error is"+e);
		}
		return false;
	}

	@Override
	public List<Location> getAllLocation(Location location) {
	    try {
	        stmt = conn.prepareStatement(
	            "SELECT l.locid, l.locname, c.name AS cityname " +
	            "FROM location l JOIN city c ON l.cid = c.cid"
	        );

	        list = new ArrayList<>();
	        rs = stmt.executeQuery();

	        while (rs.next()) {
	            Location loc = new Location();
	            loc.setLocid(rs.getInt("locid"));
	            loc.setLocname(rs.getString("locname"));
	            loc.setCityName(rs.getString("cityname")); // 🔥 city name
	            list.add(loc);
	        }
	        return list;

	    } catch (Exception e) {
	        System.out.println("Error is " + e);
	        return null;
	    }
	}


	@Override
	public boolean deleteLocationById(int id) {
		try {
			stmt =conn.prepareStatement("delete from location where locid=?");
			stmt.setInt(1, id);
			int value =stmt.executeUpdate();
			return value>0 ? true: false;
			
		}
		catch (Exception e) {
			 System.out.println("Error is"+e);
		}
		return false;
	}

	@Override
	public boolean updateLocation(Location location) {
	    try {
	        stmt = conn.prepareStatement(
	            "UPDATE location SET locname=?, cid=? WHERE locid=?"
	        );

	        stmt.setString(1, location.getLocname());
	        stmt.setInt(2, location.getCid());   // 🔥 city update
	        stmt.setInt(3, location.getLocid());

	        int value = stmt.executeUpdate();
	        return value > 0;

	    } catch (Exception e) {
	        System.out.println("Error is " + e);
	    }
	    return false;
	}

	@Override
	public List<Location> getLocationsByCityName(String cityName) {
	    try {
	        stmt = conn.prepareStatement(
	            "SELECT l.locid, l.locname, c.name AS cityname " +
	            "FROM location l JOIN city c ON l.cid = c.cid " +
	            "WHERE c.name = ?"
	        );
	        stmt.setString(1, cityName);

	        list = new ArrayList<>();
	        rs = stmt.executeQuery();

	        while (rs.next()) {
	            Location loc = new Location();
	            loc.setLocid(rs.getInt("locid"));
	            loc.setLocname(rs.getString("locname"));
	            loc.setCityName(rs.getString("cityname"));
	            list.add(loc);
	        }
	        return list;

	    } catch (Exception e) {
	        System.out.println("Error is " + e);
	        return null;
	    }
	}
	@Override
	public List<String> getLocationsByCityNameOnly(String cityName) {
	    List<String> list = new ArrayList<>();
	    try {
	        stmt = conn.prepareStatement(
	            "select l.locname from location l " +
	            "join city c on l.cid=c.cid where c.name=?"
	        );
	        stmt.setString(1, cityName);
	        rs = stmt.executeQuery();
	        while (rs.next()) {
	            list.add(rs.getString(1));
	        }
	    } catch (Exception e) {
	        System.out.println(e);
	    }
	    return list;
	}
	@Override
	public int getLocationIdByNameAndCity(String locName, int cid) {
	    try {
	        stmt = conn.prepareStatement(
	            "select locid from location where locname=? and cid=?"
	        );
	        stmt.setString(1, locName);
	        stmt.setInt(2, cid);

	        rs = stmt.executeQuery();
	        if (rs.next()) {
	            return rs.getInt("locid");
	        }
	    } catch (Exception e) {
	        System.out.println("Error getLocationIdByNameAndCity: " + e);
	    }
	    return 0; // ❌ location not found
	}




}
