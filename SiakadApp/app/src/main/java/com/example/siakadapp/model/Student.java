package com.example.siakadapp.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Student implements Serializable {
    private int id;
    private String name;
    private String email;
    private String phone;
    private String website;

    @SerializedName("company")
    private Company company;

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getWebsite() { return website; }
    public Company getCompany() { return company; }

    // Inner class for Company object in JSON, we will treat it as "Jurusan" (Major)
    public static class Company implements Serializable {
        private String name;
        public String getName() { return name; }
    }
}
