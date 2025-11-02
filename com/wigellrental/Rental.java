package com.wigellrental;

import java.util.ArrayList;
import java.util.List;

public class Rental {
    private Member member;
    private List<Item> rentedItems;
    private int rentalDays;
    private double totalCost;
    private PricePolicy pricePolicy;

    public Rental() {
    }

    public Rental(Member member, int rentalDays) {
        this.member = member;
        this.rentedItems = new ArrayList<>();
        this.rentalDays = rentalDays;
        this.pricePolicy = member.getPricePolicy();
    }

    public Rental(Member member, int rentalDays, PricePolicy pricePolicy) {
        this.member = member;
        this.rentedItems = new ArrayList<>();
        this.rentalDays = rentalDays;
        //this.pricePolicy = member.getPricePolicy();
        this.pricePolicy = pricePolicy;
    }

    public void addItem(Item item) {
        if(item != null && item.isAvailable()) {
            rentedItems.add(item);
            item.rentOut();
        } else {
            System.out.println("Objektet är inte tillgängligt för uthyrning: " + item.getName());
        }
    }

    public double calculateTotalCost() {
        double sum = 0.0;
        for (Item item : rentedItems) {
            sum += pricePolicy.calculatePrice(item.getPricePerDay(), rentalDays);
        }
        totalCost = sum;
        return totalCost;
    }

    public void setItem(Item item) {
        addItem(item);
    }
    public Item getItem() {
        return rentedItems.isEmpty() ? null : rentedItems.get(0);
    }

    public void returnAllItems() {
        for (Item item : rentedItems) {
            item.returnItem();
        }
        member.addToHistory("Uthyrning avslutad: " + rentedItems.size() + " objekt, totalt " + totalCost + " kr");
    }

    public Member getMember() {
        return member;
    }
    public List<Item> getRentedItems() {
        return new ArrayList<>(rentedItems);
    }
    public int getRentalDays() {
        return rentalDays;
    }
    public double getTotalCost() {
        return totalCost;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Uthyrning för ").append(member.getName()).append(":\n");
        for (Item item : rentedItems) {
            sb.append(" - ").append(item.getTitle()).append(" (").append(item.getPricePerDay()).append(" kr/dag)\n");
        }
        sb.append("Totalkostnad: ").append(calculateTotalCost()).append(" kr\n");
        return sb.toString();
    }
}
