package org.techhub.services;

import org.techhub.model.UserLogin;

public interface RegisterUserService {
	public boolean isAdduser(UserLogin login);
	public boolean isUserExists(String username);


}
