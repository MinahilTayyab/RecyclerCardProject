package com.example.recyclercardproject.Models;

public class PlaceModel {

    // 1. Data Variables
    int image;
    String name;
    String description;

    // 2. Constructor (Used to build an object with data)
    public PlaceModel(int image, String name, String description) {
        this.image = image;
        this.name = name;
        this.description = description;
    }

    // 3. Getter Methods (Used by the Adapter to read the data)
    public int getImage() {
        return image;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}