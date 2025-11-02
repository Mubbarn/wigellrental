package com.wigellrental;

public abstract class Item {
    private String id;
    private String name;
    private double pricePerDay;
    private boolean isAvailable;

    public Item() {
    }

    public Item(String id, String name, double pricePerDay) {
        this.id = id;
        this.name = name;
        this.pricePerDay = pricePerDay;
        this.isAvailable = true;
    }

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getPricePerDay() {
        return pricePerDay;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void rentOut() {
        isAvailable = false;
    }
    public void returnItem() {
        isAvailable = true;
    }
    public boolean isRented() {
        return !isAvailable();
    }
    public void setRented(boolean rented) {
        if (rented) rentOut();
        else returnItem();
    }
    public String getTitle() {
        return getName();
    }

    public abstract String getDescription();

    @Override
    public String toString() {
        return name + " (" + id + "), " +
                "pris per dag: " + pricePerDay + " kr, " +
                (isAvailable ? "Tillgänglig" : "Uthyrd");
    }
}

