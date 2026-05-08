package com.reptithcm.edu.dto;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Attraction {
    private int id;
    @NotBlank(message = "Name is not empty")
    @Size(max = 200, min = 5, message = "Size of name is form 5 to 200")
    private String name;

    @NotBlank(message = "Location not empty")
    private String location;
    private String description;

    @Min(value = 0, message = "Minimum is 0")
    @Max(value = 5, message = "Maximum is 5")
    private double rating;

    private String coverImage;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getDescription() {
        return description;
    }

    public double getRating() {
        return rating;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public Attraction() {
    }

    public Attraction(int id, String name, String location, String description, double rating, String coverImage) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.description = description;
        this.rating = rating;
        this.coverImage = coverImage;
    }
}
