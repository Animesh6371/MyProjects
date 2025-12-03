package com.ani.main.services;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OTPServiceImpl implements OTPService
{
	@Autowired
	private EmailService emailService;
	
	//simple im_memory map to store the Mail and OTP
	private Map<String, String> OtpStorage = new HashMap<>();
			
	@Override
	public String generateAndStoreOtp(String email) {
		Random random = new Random();
		
		int otpNumber = 100000 + random.nextInt(900000);
		String otp = String.valueOf(otpNumber);
		OtpStorage.put(email, otp);
		System.out.println("Stored OTP for " + email + ": " + otp); // For debugging
	    return otp;
	}

	@Override
	public Boolean verifyOtp(String email, String otp) {
		
		String StoredOtp = OtpStorage.get(email);
		if(StoredOtp != null && StoredOtp.equals(otp))
		{
			OtpStorage.remove(email);//if otp matches the remove it from the hash map 
			return true;
		}
		return false;
	}
	
    @Override
    public void sendOtpForRegistration(String email) {
        String otp = this.generateAndStoreOtp(email);
        String subject = "Your Rhythmo App Verification Code";
        String body = "Welcome to Rhythmo! Your One-Time Password (OTP) is: " + otp;
        emailService.sendEmail(email, subject, body);
    }

}
