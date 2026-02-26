package org.techhub.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

public class UserLogin {

	private int uid;
	private String name;
	private String email;
	private String contact;
	private String username;
	private String password;

	public UserLogin(String name, String email, String contact, String username, String password) {
		this.name = name;
		this.email = email;
		this.contact = contact;
		this.username = username;
		this.password = password;
	}

	public UserLogin() {
	}

}
