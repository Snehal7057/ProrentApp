package org.techhub.repo;

import java.util.ArrayList;
import java.util.List;

import org.techhub.dbconfig.DBInitialize;
import org.techhub.model.City;


public class CityRepoImpl extends DBInitialize implements CityRepo {
	
	private List<City>list;
	@Override
	public boolean isAddCity(City city) {
		try {
			stmt=conn.prepareStatement("insert into city values('0',?)");
			stmt.setString(1, city.getName());
			int value=stmt.executeUpdate();
			if(value>0) {
				System.out.println("City added");
				return true;
			}
			else {
				System.out.println("problem");
				return false ;
			}
			
		} catch (Exception e) {
			System.out.println("error is"+e);
			return false ;
		}
		
	}


	@Override
	public List<City> getAllCities() {
		try {
			stmt=conn.prepareStatement("select *from city");
			list=new ArrayList<City>();
			rs=stmt.executeQuery();
			while(rs.next()) {
				City c=new City();
				c.setCid(rs.getInt(1));
				c.setName(rs.getString(2));
				list.add(c);
				
			}
			return list;
		} catch (Exception e) {
			System.out.println("Error is"+e);
			return null;
		}
	
	}


	@Override
	public boolean deleteCityById(int cid) {
		try {
			stmt=conn.prepareStatement("delete from city where cid=?");
			stmt.setInt(1, cid);
			int value=stmt.executeUpdate();
			if(value>0) {
				System.out.println("city deleted");
				return true;
			}
			else {
				System.out.println("not deleted");
				return false;
			}
			
		} catch (Exception e) {
			System.out.println("error is"+e);
			return false;
		}
		
	}


	@Override
	public boolean updateCityById(City city) {
	    try {
	        stmt = conn.prepareStatement(
	            "UPDATE city SET Name=? WHERE cid=?"
	        );

	        stmt.setString(1, city.getName()); 
	        stmt.setInt(2, city.getCid());    
System.out.println(city.getName());
	        return stmt.executeUpdate() > 0;

	    } catch (Exception e) {
	        System.out.println("Update error: " + e);
	        return false;
	    }
	}
	
	public int getCityIdByName(String name) {
	    try {
	        stmt = conn.prepareStatement("select cid from city where name=?");
	        stmt.setString(1, name);
	        rs = stmt.executeQuery();
	        if (rs.next()) {
	            return rs.getInt(1);
	        }
	    } catch (Exception e) {
	        System.out.println("Error is " + e);
	    }
	    return 0;
	}
	@Override
	public List<String> getAllCityNames() {
	    List<String> list = new ArrayList<>();
	    try {
	        stmt = conn.prepareStatement("select Name from city");
	        rs = stmt.executeQuery();
	        while (rs.next()) {
	            list.add(rs.getString(1));
	        }
	    } catch (Exception e) {
	        System.out.println(e);
	    }
	    return list;
	}



		
	}
 
  

