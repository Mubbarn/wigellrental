package com.wigellrental;

public class StandardPricePolicy implements PricePolicy {

    @Override
    public double calculatePrice (double basePricePerDay, int rentalDays) {
        return basePricePerDay * rentalDays;
    }

    @Override
    public String getPolicyName() {
        return "Standardpris";
    }
}
