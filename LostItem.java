package com.smartcampus.model;

import java.time.LocalDate;

public class LostItem extends Item {

    private static final long serialVersionUID = 1L;

    private final String reporterName;

    public LostItem(String name, String color, String category,
                    String location, LocalDate date,
                    String description, String reporterName) {
        super(name, color, category, location, date, description);
        this.reporterName = reporterName;
    }

    public String getReporterName() {
        return reporterName;
    }

    @Override
    public String getType() {
        return "LOST";
    }
}
