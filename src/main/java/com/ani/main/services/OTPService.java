package com.ani.main.services;

public interface OTPService 
{
	/*generate and store the otp for the specific user and send the email to the user*/
	String generateAndStoreOtp(String email);
	
	
	//verify the otp
	Boolean verifyOtp(String email,String otp);
	
	void sendOtpForRegistration(String email);
	
}
