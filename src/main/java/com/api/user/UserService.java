package com.api.user;

import org.springframework.stereotype.Service;

@Service
public class UserService {
	public String getProfile() {
		return "User Profile";
	}
}
