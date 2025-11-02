package com.wigellrental;

public class Appliance extends Item {
    private String type;
    private String brand;
    private String description;


    public Appliance() {
    }

    public Appliance(String id, String name, double pricePerDay, String type, String brand, String description) {
        super(id, name, pricePerDay);
        this.type = type;
        this.brand = brand;
        this.description = description;

    }

    public String getType() {
        return type;
    }
    public String getBrand() {
        return brand;
    }
    public String getDescriptionText() {
        return description;
    }


    @Override
    public String getDescription() {
        return type + " - " + brand + " (" + getName() + ")";
    }

    @Override
    public String toString() {
        return super.toString() + " - Tillbehör: " + getDescription() + ", " + description;
    }


}
