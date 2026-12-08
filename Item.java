package com.smartcampus.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

public abstract class Item implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String id;
    private final String name;
    private final String color;
    private final String category;
    private final String location;
    private final LocalDate date;
    private final String description;
    private String status;

    protected Item(String name, String color, String category,
                   String location, LocalDate date, String description) {
        this.id = UUID.randomUUID().toString()
                .substring(0, 8).toUpperCase();
        this.name = name;
        this.color = color;
        this.category = category;
        this.location = location;
        this.date = date;
        this.description = description;
        this.status = "OPEN";
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public String getCategory() {
        return category;
    }

    public String getLocation() {
        return location;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public abstract String getType();

    public boolean matches(Item other) {
        return name.equalsIgnoreCase(other.name)
                && color.equalsIgnoreCase(other.color)
                && category.equalsIgnoreCase(other.category);
    }
}
