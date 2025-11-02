package com.wigellrental;

public class StudentPricePolicy implements PricePolicy {
    private static final double DISCOUNT_RATE = 0.15;

    @Override
    public double calculatePrice(double basePricePerDay, int rentalDays) {
        double total = basePricePerDay * rentalDays;
        return total * (1 - DISCOUNT_RATE);
    }
    @Override
    public String getPolicyName() {
        return "Studentpris (15% rabatt)";
    }
}
