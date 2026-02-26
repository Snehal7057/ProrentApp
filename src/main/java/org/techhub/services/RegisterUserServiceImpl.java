 package org.techhub.services;

import org.techhub.model.UserLogin;
import org.techhub.repo.RegisterUserRepo;
import org.techhub.repo.RegisterUserRepoImpl;

public class RegisterUserServiceImpl implements RegisterUserService {
	RegisterUserRepo repo=new RegisterUserRepoImpl();

	@Override
	public boolean isAdduser(UserLogin login) {
		// TODO Auto-generated method stub
		return repo.isAdduser(login);
	}

	@Override
	public boolean isUserExists(String username) {
		// TODO Auto-generated method stub
		return repo.isUserExists(username);
	}

}
