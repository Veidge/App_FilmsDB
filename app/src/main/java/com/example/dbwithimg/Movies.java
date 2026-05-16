package com.example.dbwithimg;

public class Movies {

    private String name;
    private double rating;
    private int censor;
    private  int imgResource;
    private String description;

    public Movies() {

    }

    public Movies(String name, double rating, int censor, int imgResource, String description) {
        this.name = name;
        this.rating = rating;
        this.censor = censor;
        this.imgResource = imgResource;
        this.description = description;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRating() {
        return this.rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getCensor() {
        return this.censor;
    }

    public void setCensor(int censor) {
        this.censor = censor;
    }

    public int getImgResource() {
        return this.imgResource;
    }

    public void setImgResource(int imgResource) {
        this.imgResource = imgResource;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
