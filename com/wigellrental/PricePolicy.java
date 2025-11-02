package com.wigellrental;

public interface PricePolicy {
    double calculatePrice(double basePricePerDay, int rentalDays);
    String getPolicyName();
}
