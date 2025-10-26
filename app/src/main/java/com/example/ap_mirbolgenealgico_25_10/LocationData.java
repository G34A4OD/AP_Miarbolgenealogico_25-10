package com.example.ap_mirbolgenealgico_25_10;

public class LocationData {
    private String title;
    private String description;
    private String familyMember;
    private int locationImageRes;
    private int familyImageRes;
    private double latitude;
    private double longitude;

    public LocationData(String title, String description, String familyMember, 
                       int locationImageRes, int familyImageRes, double latitude, double longitude) {
        this.title = title;
        this.description = description;
        this.familyMember = familyMember;
        this.locationImageRes = locationImageRes;
        this.familyImageRes = familyImageRes;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Getters
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getFamilyMember() { return familyMember; }
    public int getLocationImageRes() { return locationImageRes; }
    public int getFamilyImageRes() { return familyImageRes; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
}
