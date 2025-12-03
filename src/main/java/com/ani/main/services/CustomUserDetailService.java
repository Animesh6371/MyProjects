package com.ani.main.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ani.main.entity.Register;
import com.ani.main.repository.UserRepository;

@Service
public class CustomUserDetailService implements UserDetailsService {
	
	@Autowired
	private UserRepository userRepository;

		
		@Override
	    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

	        // --- THIS IS THE FIX ---
	        // Find the user from the repository. This returns an Optional.
	        Register user = userRepository.findByEmail(email)
	                .orElseThrow(() -> new UsernameNotFoundException("User not found with Email : " + email));
		
		if(user == null)
		{
			throw new UsernameNotFoundException("User not found with Email : " + email);
		}
		
		return User.builder()
				.username(user.getEmail())
				.password(user.getPassword())
				.roles("user")
				.build();		
	}

}
