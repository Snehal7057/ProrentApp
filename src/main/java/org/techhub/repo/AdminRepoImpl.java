package org.techhub.repo;

import org.techhub.dbconfig.DBInitialize;
import org.techhub.model.AdminLogin;

public class AdminRepoImpl extends DBInitialize implements AdminRepo{

	@Override
	public boolean isEmployee(AdminLogin login) {
		try {
		stmt=conn.prepareStatement("select * from admin where username=? and password=?");
		stmt.setString(1, login.getAdminusername());
		stmt.setString(2, login.getAdminpassword());
			
		rs=stmt.executeQuery();
		if(rs.next()) {
			
	    System.out.println("admin login");
	    return true;
		}
		else {
			System.out.println("problem");
			return false;
		}
		} catch (Exception e) {
			System.out.println("error is"+e);
		}
		return false;
	}

}
