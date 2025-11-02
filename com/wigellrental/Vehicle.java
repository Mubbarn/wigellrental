package com.wigellrental;

public class Vehicle extends Item {
    private String brand;
    private String model;
    private String fuelType;

    public Vehicle() {
    }

    public Vehicle(String id, String name, double pricePerDay, String brand, String model, String fuelType) {
        super(id, name, pricePerDay);
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    public String getBrand() {
        return brand;
    }
    public String getModel() {
        return model;
    }
    public String getFuelType() {
        return fuelType;
    }

    @Override
    public String getDescription() {
        return brand + " " + model;
    }

    @Override
    public String toString() {
        return super.toString() + " - Fordon: " + brand + " " + model + ", " + fuelType;
    }
}
