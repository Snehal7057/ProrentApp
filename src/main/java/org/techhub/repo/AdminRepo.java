package org.techhub.repo;

import org.techhub.model.AdminLogin;

public interface AdminRepo {
	public boolean isEmployee(AdminLogin login);

}
