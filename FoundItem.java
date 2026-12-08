package com.smartcampus.model;

import java.time.LocalDate;

public class FoundItem extends Item {

    private static final long serialVersionUID = 1L;

    private final String finderName;

    public FoundItem(String name, String color, String category,
                     String location, LocalDate date,
                     String description, String finderName) {
        super(name, color, category, location, date, description);
        this.finderName = finderName;
    }

    public String getFinderName() {
        return finderName;
    }

    @Override
    public String getType() {
        return "FOUND";
    }
}
