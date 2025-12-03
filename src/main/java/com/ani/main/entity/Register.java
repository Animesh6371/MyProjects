package com.ani.main.entity;

import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "users") // A more standard table name
public class Register {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Using Long is a best practice for IDs

    private String firstName; // Corrected naming convention
    private String lastName;  // Corrected naming convention
    private String gender;
    
    @Column(unique = true, nullable = false) // Emails should be unique and not null
    private String email;
    
    private String phone;
    private String password;
    
    @Transient // This field will not be saved in the database
    private String confirmPassword;

    private boolean verified = false; // The necessary field for OTP

    @OneToMany(mappedBy = "register", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Myfevorites> fevorites;

    // --- Constructors ---
    public Register() {
        super();
    }

    // --- Getters and Setters (with corrected names) ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }
    
    public List<Myfevorites> getFevorites() {
        return fevorites;
    }

    public void setFevorites(List<Myfevorites> fevorites) {
        this.fevorites = fevorites;
    }
}