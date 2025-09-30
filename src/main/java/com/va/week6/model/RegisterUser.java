package com.va.week6.model;

public class RegisterUser {
    private String userId;     // user ID (5-12 digits)
    private String pass;       // password
    private String fullName;   // name (<=20 chars)
    private String country;
    private String zip;


    private String username;      // login username
    private String userEmail;     // email
    private String preferredName; // preferred name
    private String address;

    public RegisterUser() {}

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getPass() { return pass; }
    public void setPass(String pass) { this.pass = pass; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getZip() { return zip; }
    public void setZip(String zip) { this.zip = zip; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getPreferredName() { return preferredName; }
    public void setPreferredName(String preferredName) { this.preferredName = preferredName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
