package com.wigellrental;

import java.util.*;

public class Inventory {
    private final Map<String, Item> items = new HashMap<>();

    public void addItem(Item item) {
        items.put(item.getId(), item);
    }
    public Item getItem(String id) {
        return items.get(id);
    }
    public boolean removeItem(String id) {
        return items.remove(id) != null;
    }
    public Collection<Item> getAllItems() {
        return items.values();
    }
    public void listAllItems() {
        System.out.println("Alla objekt");
        if(items.isEmpty()) {
            System.out.println("Inga objekt registrerade.");
            return;
        }
        for (Item item : items.values()) {
            System.out.println(item);
        }
    }

    public void listAvailableItems() {
        System.out.println("Tillgängliga objekt");
        boolean found = false;
        for(Item item : items.values()) {
            if(item.isAvailable()) {
                System.out.println(item);
                found = true;
            }
        }
        if(!found) System.out.println("Inga tillgängliga objekt just nu.");
    }
    public void filterByType(String type) {
        System.out.println("Filter " + type);
        boolean found = false;
        for (Item item : items.values()) {
            if (type.equalsIgnoreCase("Bil") && item instanceof Vehicle) {
                System.out.println(item);
                found = true;
            } else if (type.equalsIgnoreCase("Tillbehör") && item instanceof Appliance) {
                System.out.println(item);
                found = true;
            }
        }
        if (!found) System.out.println("Inga objekt av typen " + type + " hittades.");
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Inventarielista: \n");
        for(Item item : items.values()) {
            sb.append(" - ").append(item).append("\n");
        }
        return sb.toString();
    }
}
