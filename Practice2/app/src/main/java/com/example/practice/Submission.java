package com.example.practice;

public class Submission {
    private String name;
    private String email;
    private String phone;
    private String country;
    private String message;

    public Submission(String name, String email, String phone, String country, String message) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.country = country;
        this.message = message;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getCountry() { return country; }
    public String getMessage() { return message; }
}