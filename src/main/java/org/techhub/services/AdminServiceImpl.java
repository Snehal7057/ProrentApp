package org.techhub.services;

import org.techhub.model.AdminLogin;
import org.techhub.repo.AdminRepo;
import org.techhub.repo.AdminRepoImpl;

public class AdminServiceImpl implements AdminService {
	AdminRepo admin=new AdminRepoImpl();

	@Override
	public boolean isEmployee(AdminLogin login) {
		return admin.isEmployee(login);
	}

}
