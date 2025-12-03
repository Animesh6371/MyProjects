package com.ani.main.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ani.main.entity.Myfevorites;
import com.ani.main.entity.Playlist;
import com.ani.main.entity.Register;
import com.ani.main.repository.FevoriteRepo;
import com.ani.main.repository.PlaylistRepository;
import com.ani.main.services.OTPService;
import com.ani.main.services.UserService;
import com.ani.main.services.YouTubeService;


@Controller
public class UserController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private FevoriteRepo fevoriteRepo;
    
    @Autowired
    private PlaylistRepository playlistRepository;
    
    @Autowired
    private OTPService otpService;
    
    @Autowired
    private YouTubeService youTubeService;
    
    @GetMapping("/regpage")
    public String openRegister(Model model) {
        model.addAttribute("register", new Register());
        return "registration";
    }
    @GetMapping("/logpage")
    public String openLogin (@RequestParam( required = false) boolean success , Model model) {
    	model.addAttribute("register", new Register());
    	
    	// Check for success message after OTP verification
        if (success) {
            model.addAttribute("successMsg", "Verification successful! Please log in.");
        }
        return "login";
    }

    @PostMapping("/regform")
    public String submitForm(@ModelAttribute Register register, Model model) 
    {

        // Check password confirmation
        if (!register.getPassword().equals(register.getConfirmPassword())) 
        {
            model.addAttribute("errorMsg", "Passwords do not match");
            return "registration";
        }

        // Try to register user
        boolean status = userService.registerUser(register);


        if (status) {
            // It just tells the service to do the work.
            otpService.sendOtpForRegistration(register.getEmail());
            return "redirect:/verify-otp-page?email=" + register.getEmail();
        } else {
            model.addAttribute("errorMsg", "Email already exists or registration failed");
            return "registration";
        }
    }
    
    @GetMapping("/profile")
    public String profilepage(Model model, Authentication authentication ) 
    {
        if (authentication == null || !authentication.isAuthenticated()) 
        {
            return "redirect:/logpage";
        }

        String email = authentication.getName();  // Spring Security logged-in email
        Register user = userService.findByEmail(email);

        if (user == null)
        {
            return "redirect:/logpage";
        }

        model.addAttribute("user", user);
        return "profile"; // → profile.html
    }
    
    @GetMapping("/Q&A")
    public String goToQNA()
    {
    	return"Q&A";
    }
    
    @GetMapping("/feedBack")
    public String feedBackPage()
    {
    	return"feedBack";
    }

    @GetMapping("/playlist")
    public String playListPage(Model model, Authentication authentication) {
        // 1. Get the logged-in user
        String email = authentication.getName();
        Register user = userService.findByEmail(email);

        if (user == null) {
            return "redirect:/logpage";
        }

        // 2. Find all playlists for that user
        List<Playlist> userPlaylists = playlistRepository.findByUser(user);

        // 3. Add the playlists to the model so the HTML page can use them
        model.addAttribute("playlists", userPlaylists);

        // 4. Return the HTML page
        return "playlist";
    }
    
    @GetMapping("/mainPage")
    public String openMainPage(Model model, Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            String email = authentication.getName(); // logged-in user's email
            Register user = userService.findByEmail(email);
            model.addAttribute("user", user);
        } else {
            model.addAttribute("guest", true);
        }
        return "mainPage";
    }
    
    @GetMapping("/favorite") // The URL path should be /favorites to match the nav link
    public String showFavorites(Model model, Authentication authentication) {
        // 2. Check if a user is logged in
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/logpage"; // If not, send them to login
        }

        // 3. Get the logged-in user's details
        String email = authentication.getName();
        Register user = userService.findByEmail(email);

        if (user == null) {
            // This is unlikely if authenticated, but a good safety check
            return "redirect:/logpage";
        }

        // 4. Use the user's ID to find all their favorites from the repository
        // Note: Casting user.getId() to int to match the repository method signature
        
        List<Myfevorites> favoritesList = fevoriteRepo.findByRegisterId(user.getId()); // No cast needed
        // 5. Add the retrieved list to the model with the name "favorites"
        model.addAttribute("favorites", favoritesList);
        
        // 6. Return the template name
        return "favorite";
    }
    @GetMapping("/downloads")
    public String getDownloads(Model model,Authentication authentication) {
        if(authentication == null || !authentication.isAuthenticated())
        {
        	return "redirect:/logpage";
        }
        
        String email = authentication.getName();
        Register user = userService.findByEmail(email);
        
        if(user == null)
        {
        	return "redirect:/logpage";
        }
        
        return "downloads";
    }
    @GetMapping("/trending")
    public String openTreanding(Model model, Authentication authentication)
    {
    	if(authentication == null || !authentication.isAuthenticated())
    	{
    		return"redirect:/logpage";
    	}
    	
    	List<Map<String,String>> trendingSongs = youTubeService.getTrendingMusic("IN");
    	model.addAttribute("songs",trendingSongs);
    	return"trending";
    }
  
 }

