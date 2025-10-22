package com.example.fooddeliveryapp.model;

import androidx.fragment.app.strictmode.SetRetainInstanceUsageViolation;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "Orders")
public class Orders {

    @PrimaryKey(autoGenerate = true)
    Integer id;

    @ColumnInfo(name = "img")
    String img;

    @ColumnInfo(name = "name")
    String name;

    @ColumnInfo(name = "count")
    Integer count;

    @ColumnInfo(name = "description")
    String description;

    @ColumnInfo(name = "username")
    String username;

    @ColumnInfo(name = "phone")
    String phone;

    @ColumnInfo(name = "price")
    Double price;

    public Orders(Integer id, String img, String name, Integer count, String description, String username, String phone, Double price) {
        this.id = id;
        this.img = img;
        this.name = name;
        this.count = count;
        this.description = description;
        this.username = username;
        this.phone = phone;
        this.price = price;
    }

    @Ignore
    public Orders(String img, String name, Integer count, String description, String username, String phone, Double price) {
        this.img = img;
        this.name = name;
        this.count = count;
        this.description = description;
        this.username = username;
        this.phone = phone;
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

    public Integer getCount() {
        return count;
    }

    public String getDescription() {
        return description;
    }

    public String getUsername() {
        return username;
    }

    public String getPhone() {
        return phone;
    }

    public Double getPrice() {
        return price;
    }
}
