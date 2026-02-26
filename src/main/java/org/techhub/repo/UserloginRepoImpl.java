package org.techhub.repo;

import java.sql.Connection;
import java.sql.SQLException;

import org.techhub.dbconfig.DBInitialize;
import org.techhub.model.UserLogin;

public class UserloginRepoImpl extends DBInitialize implements UserLoginRepo{

	@Override
	public boolean isUser(UserLogin login) {
		try {
			stmt=conn.prepareStatement("select * from user where username=? and password=?");
			stmt.setString(1, login.getUsername());
			stmt.setString(2, login.getPassword());
			rs=stmt.executeQuery();
			if(rs.next()) {
				System.out.println("user login");
				return true;
			}
			else {
				System.out.println("problem");
				return false;
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return false;
	}

}
