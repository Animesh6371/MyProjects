package com.ani.main.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.ani.main.services.CustomUserDetailService;

@Configuration
public class SecurityConfig {

    private final CustomUserDetailService customUserDetailService;

    // ✅ Constructor Injection (only for CustomUserDetailService)
    public SecurityConfig(CustomUserDetailService customUserDetailService) {
        this.customUserDetailService = customUserDetailService;
    }

    // ✅ Bean for password encoding
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ✅ DaoAuthenticationProvider bean
    @Bean
    DaoAuthenticationProvider authenticationProvider() 
    {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(customUserDetailService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    // ✅ Security filter chain config
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // Public pages
                .requestMatchers("/", "/mainPage", "/about", "/contactUs", "/privacyPolicy",
                                 "/index", "/logpage", "/regpage", "/regform").permitAll()

                // Pages only for logged-in users
                .requestMatchers("/playlist/**", "/profile/**", "/downloads/**","/trending/**").authenticated()

                // Any other request allowed
                .anyRequest().permitAll()
            )

            // Login config
            .formLogin(form -> form
                .loginPage("/logpage")                // custom login page
                .loginProcessingUrl("/logpage")       // Spring Security handles POST here
                .usernameParameter("email")           // <input name="email">
                .passwordParameter("password")        // <input name="password">
                .defaultSuccessUrl("/mainPage", true) // always go to mainPage after login
                .permitAll()
            )
            
            .oauth2Login(oauth -> oauth
                    .loginPage("/login")   // optional custom login page
                    .defaultSuccessUrl("/mainPage", true) // redirect after success
                )
            
            

            // Logout config
            .logout(logout -> logout
                    .logoutUrl("/logout") // The URL that triggers logout
                    .logoutSuccessUrl("/logpage?logout") // Redirect here after successful logout
                    .invalidateHttpSession(true) // Invalidate the user's session
                    .deleteCookies("JSESSIONID") // Delete the session cookie
                    .permitAll()
                );

        // ✅ Register custom authentication provider
        http.authenticationProvider(authenticationProvider());

        return http.build();
    }
}
