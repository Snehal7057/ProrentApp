package org.techhub.services;

import org.techhub.model.UserLogin;
import org.techhub.repo.UserLoginRepo;
import org.techhub.repo.UserloginRepoImpl;

public class UserLoginServiceImpl implements UserLoginService{
	UserLoginRepo userLogin=new UserloginRepoImpl();

	@Override
	public boolean isUser(UserLogin login) {
		// TODO Auto-generated method stub
		return userLogin.isUser(login);
	}

}
