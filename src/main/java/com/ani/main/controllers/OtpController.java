package com.ani.main.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ani.main.services.OTPService;
import com.ani.main.services.UserService;


@Controller
public class OtpController {
	
	@Autowired
	private UserService service;

    @Autowired
    private OTPService otpService;


    // This method shows the otp-verification.html page
    @GetMapping("/verify-otp-page")
    public String showOtpPage(@RequestParam String email, Model model) {
        model.addAttribute("email", email);
        return "otp"; 
    }

    // This method handles the OTP submission from the form
    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String email, @RequestParam String otp, Model model) {
        boolean isValid = otpService.verifyOtp(email, otp);

        if (isValid) {
            // Redirect to the UserController's login page on success
        	 // Add this line back in to save the user's verified status
            service.verifyUser(email);
            return "redirect:/logpage?success=true"; 
        } else {
            // If OTP is wrong, go back to the verification page and show an error
            model.addAttribute("errorMsg", "Invalid OTP. Please try again.");
            model.addAttribute("email", email);
            return "otp";
        }
    }
    
    @GetMapping("/resend-otp")
    public String resendOtp(@RequestParam String email, RedirectAttributes redirectAttributes) {
        // Generate and send a new OTP
        otpService.sendOtpForRegistration(email); 
        
        // Add a message to show on the page
        redirectAttributes.addFlashAttribute("successMsg", "A new OTP has been sent to your email.");
        
        // Redirect back to the verification page
        return "redirect:/verify-otp-page?email=" + email;
    }
    
    
    
    @GetMapping("/forgetPass")
    public String getMethodName() {
        return "forgetPass";
    }
    
}