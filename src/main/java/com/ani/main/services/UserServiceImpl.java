package com.ani.main.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ani.main.entity.Register;
import com.ani.main.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService
{
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Override
	public boolean registerUser(Register register) 
	{

		try
		{
			
			//it will encode your password before saving;
			register.setPassword(passwordEncoder.encode(register.getPassword()));
			userRepository.save(register);
			return true;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return false;
		}
	}


	@Override
	public Register findByEmail(String email) {
		return userRepository.findByEmail(email)
				.orElseThrow(()->new UsernameNotFoundException("User not found"));
	}


	@Override
	public void verifyUser(String email) {
		 // Find the user
        Register user = findByEmail(email);
        
        // Mark them as verified
        user.setVerified(true);
        
        // Save the change to the database
        userRepository.save(user);
		
	}

}
