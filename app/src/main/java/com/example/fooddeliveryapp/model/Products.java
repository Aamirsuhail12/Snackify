package com.example.fooddeliveryapp.model;

public class Products {

    Integer id;
    String img,name,description;
    Double price;

    public Products(Integer id, String img, String name, String description, Double price) {
        this.id = id;
        this.img = img;
        this.name = name;
        this.description = description;
        this.price = price;
    }

    public Integer getId() {
        return id;
    }

    public String getImg() {
        return img;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Double getPrice() {
        return price;
    }
}
