package org.techhub.repo;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


import org.techhub.dbconfig.DBInitialize;
import org.techhub.model.PropertyCategory;

public class CategoryRepoImpl extends DBInitialize implements CategoryRepo{

	@Override
	public boolean addCategory(PropertyCategory model) {
		try {
			stmt=conn.prepareStatement("Insert into propcategory(Catid,Catname) values(?,?)");
			stmt.setInt(1, model.getCatid());
			stmt.setString(2, model.getCatname());
			int value =stmt.executeUpdate();
			return value>0? true:false;
		}
		catch (Exception e) {
			System.out.println("Error is"+e);
		}
		return false;
	}

	@Override
	public List<PropertyCategory> viewAllCategories() {
		List<PropertyCategory> catmodel= new ArrayList<PropertyCategory>();
		try {
			stmt = conn.prepareStatement("select *from propcategory");
		    ResultSet rs=stmt.executeQuery();
		    while(rs.next()) {
		    	PropertyCategory propModel=new PropertyCategory();
		    	propModel.setCatid(rs.getInt("Catid"));
		    	propModel.setCatname(rs.getString("Catname"));
		    	catmodel.add(propModel);
		    }
		    
		}
		catch (Exception e) {
	    	System.out.println("Error is"+e);
		}
		return catmodel;
	}

	@Override
	public boolean deleteCategory(int id) {
		try {
			stmt=conn.prepareStatement("delete from propcategory where Catid=?");
			stmt.setInt(1, id);
			int value=stmt.executeUpdate();
			return value>0? true:false;
		}
		catch (Exception e) {
			System.out.println("Error is"+e);
		}
		return false;
	}

	@Override
	public boolean updateCategory(PropertyCategory model) {
		try {
			stmt=conn.prepareStatement("update propcategory set Catname=? where Catid=?");
			stmt.setString(1,model.getCatname() );
			stmt.setInt(2,model.getCatid());
			
			int value=stmt.executeUpdate();
			return value>0? true:false;
		}
		catch (Exception e) {
			System.out.println("Error is"+e);
		}
		return false;
	}

	
	
	

}
