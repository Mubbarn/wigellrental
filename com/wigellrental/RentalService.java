package com.wigellrental;

import java.util.*;
import java.util.ArrayList;
import java.util.List;

public class RentalService {
    private Inventory inventory;
    private MemberRegistry memberRegistry;
    private final List<Rental> activeRentals = new ArrayList<>();
    private final List<Rental> completedRentals = new ArrayList<>();

    public RentalService() {

    }

    public RentalService(Inventory inventory, MemberRegistry memberRegistry) {
        this.inventory = inventory;
        this.memberRegistry = memberRegistry;
    }

    public boolean returnItem(String itemId) {
        Rental rentalToEnd = null;
        Item returnedItem = null;

        // Leta upp uthyrningen som innehåller objektet
        for (Rental r : activeRentals) {
            for (Item rentedItem : r.getRentedItems()) {
                if (rentedItem.getId().equalsIgnoreCase(itemId)) {
                    rentalToEnd = r;
                    returnedItem = rentedItem;
                    break;
                }
            }
            if (rentalToEnd != null) break;
        }

        if (rentalToEnd != null && returnedItem != null) {

            returnedItem.setRented(false);


            rentalToEnd.getMember().addToHistory(
                    "Återlämnat: " + returnedItem.getName() +
                            ", totalt " + rentalToEnd.calculateTotalCost() + " kr"
            );


            completedRentals.add(rentalToEnd);
            activeRentals.remove(rentalToEnd);

            System.out.println(returnedItem.getTitle() + " har returnerats.");
            return true;
        }

        System.out.println("Objektet hittades inte eller var inte uthyrt.");
        return false;
    }


        public void createRental(Member member, Item item, int days) {
        PricePolicy policy = switch (member.getLevel().toLowerCase()) {
            case "student" -> new StudentPricePolicy();
            case "senior" -> new SeniorPricePolicy();
            default -> new StandardPricePolicy();
        };
        Rental rental = new Rental(member, days, policy);
        rental.setItem(item);
        item.setRented(true);
        activeRentals.add(rental);
        }

        public void listActiveRentals() {
            System.out.println("Aktiva uthyrningar");
            if (activeRentals.isEmpty()) {
                System.out.println("Inga aktiva uthyrningar.");
                return;
            }
            for (Rental r : activeRentals){
                System.out.println(r);
            }
        }
        public double calculateTotalIncome() {
        double total = 0;
        for (Rental r : completedRentals) {
            total += r.calculateTotalCost();
        }
        return total;
        }
    }


