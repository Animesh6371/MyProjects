package com.ani.main.services;

import com.ani.main.entity.Register;

public interface UserService 
{
	public boolean registerUser(Register register);
	
	
	
	// ✅ New method to fetch full user details
	public Register findByEmail(String email);
	
	 void verifyUser(String email);
}
