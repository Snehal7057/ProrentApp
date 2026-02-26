package org.techhub.repo;

import org.techhub.model.UserLogin;

public interface RegisterUserRepo {
	public boolean isAdduser(UserLogin login);
	public boolean isUserExists(String username);


}
